package com.phantasmalknight.alloy_fundamentals.mixin;

import com.phantasmalknight.alloy_fundamentals.item.ModItems;
import com.phantasmalknight.alloy_fundamentals.tags.ModTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

@Mixin(LootTable.class)
public abstract class LootTableMixin {

    @Shadow
    private ContextKeySet paramSet;

    private static final ResourceKey<LootTable> TF_TIER_3_KEY = ResourceKey.create(
            Registries.LOOT_TABLE,
            Identifier.fromNamespaceAndPath("treasure_fundamentals", "tiers/tier_3")
    );

    @ModifyVariable(
            method = "getRandomItemsRaw(Lnet/minecraft/world/level/storage/loot/LootContext;Ljava/util/function/Consumer;)V",
            at = @At("HEAD"),
            argsOnly = true
    )
    private Consumer<ItemStack> alloyFundamentals$replaceLoot(Consumer<ItemStack> originalOutput, LootContext context) {
        if (paramSet != LootContextParamSets.CHEST && paramSet != LootContextParamSets.VAULT) {
            return originalOutput;
        }

        HolderGetter.Provider resolver = context.getResolver();
        Optional<Holder.Reference<LootTable>> tier3Holder = resolver
                .lookupOrThrow(Registries.LOOT_TABLE)
                .get(TF_TIER_3_KEY);

        boolean isTfTier3 = tier3Holder.isPresent() && tier3Holder.get().value() == (Object) this;

        return stack -> {
            if (stack.isEmpty()) {
                originalOutput.accept(stack);
                return;
            }

            RandomSource random = context.getRandom();

            // 1. Standalone / non-TF chests: convert disabled Copper Gear into Rose Gold Nuggets or Ingot
            if (stack.is(ModTags.Items.DISABLED_COPPER_GEAR)) {
                if (random.nextFloat() < 0.20f) {
                    originalOutput.accept(new ItemStack(ModItems.ROSE_GOLD_INGOT, 1));
                } else {
                    int nuggetCount = random.nextIntBetweenInclusive(2, 5);
                    originalOutput.accept(new ItemStack(ModItems.ROSE_GOLD_NUGGET, nuggetCount));
                }
                return;
            }

            // 2. Treasure Fundamentals Tier 3: Rose Gold overtakes Iron Gear at Enchantment Level 20
            if (isTfTier3) {
                Item roseGoldEquivalent = getRoseGoldEquivalent(stack.getItem());
                if (roseGoldEquivalent != null) {
                    ItemStack roseGoldStack = new ItemStack(roseGoldEquivalent);
                    Stream<Holder<Enchantment>> enchantPool = resolver
                            .lookupOrThrow(Registries.ENCHANTMENT)
                            .get(EnchantmentTags.ON_RANDOM_LOOT)
                            .map(HolderSet::stream)
                            .orElseGet(Stream::empty);

                    roseGoldStack = EnchantmentHelper.enchantItem(random, roseGoldStack, 20, enchantPool);
                    originalOutput.accept(roseGoldStack);
                    return;
                }
            }

            originalOutput.accept(stack);
        };
    }

    private static Item getRoseGoldEquivalent(Item item) {
        if (item == Items.IRON_SWORD) return ModItems.ROSE_GOLD_SWORD;
        if (item == Items.IRON_SPEAR) return ModItems.ROSE_GOLD_SPEAR;
        if (item == Items.IRON_PICKAXE) return ModItems.ROSE_GOLD_PICKAXE;
        if (item == Items.IRON_AXE) return ModItems.ROSE_GOLD_AXE;
        if (item == Items.IRON_SHOVEL) return ModItems.ROSE_GOLD_SHOVEL;
        if (item == Items.IRON_HOE) return ModItems.ROSE_GOLD_HOE;
        if (item == Items.IRON_HELMET) return ModItems.ROSE_GOLD_HELMET;
        if (item == Items.IRON_CHESTPLATE) return ModItems.ROSE_GOLD_CHESTPLATE;
        if (item == Items.IRON_LEGGINGS) return ModItems.ROSE_GOLD_LEGGINGS;
        if (item == Items.IRON_BOOTS) return ModItems.ROSE_GOLD_BOOTS;
        return null;
    }
}
