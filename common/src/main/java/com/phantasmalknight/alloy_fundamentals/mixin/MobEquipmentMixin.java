package com.phantasmalknight.alloy_fundamentals.mixin;

import com.phantasmalknight.alloy_fundamentals.item.ModItems;
import com.phantasmalknight.alloy_fundamentals.tags.ModTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mob.class)
public abstract class MobEquipmentMixin {

    @Inject(method = "populateDefaultEquipmentSlots", at = @At("TAIL"))
    private void alloyFundamentals$handleMobGear(RandomSource random, DifficultyInstance difficulty, CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        boolean upgradeToRoseGold = random.nextFloat() < 0.30f;

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack current = self.getItemBySlot(slot);
            if (current.isEmpty()) continue;

            if (current.is(ModTags.Items.DISABLED_COPPER_GEAR)) {
                self.setItemSlot(slot, ItemStack.EMPTY);
            } else if (upgradeToRoseGold) {
                Item roseGold = getRoseGoldEquivalent(current.getItem());
                if (roseGold != null) {
                    self.setItemSlot(slot, new ItemStack(roseGold));
                }
            }
        }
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
