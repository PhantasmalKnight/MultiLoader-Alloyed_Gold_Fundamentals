package com.phantasmalknight.alloy_fundamentals.mixin;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeMap;
import net.minecraft.world.item.crafting.RecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Mixin(RecipeManager.class)
public abstract class RecipeManagerMixin {

    @Shadow
    @Mutable
    private RecipeMap recipes;

    @Shadow
    @Mutable
    private Collection<RecipeHolder<?>> learnableRecipes;

    @Inject(method = "finalizeRecipeLoading", at = @At("HEAD"))
    private void alloyFundamentals$filterCopperGearRecipes(FeatureFlagSet enabledFlags, CallbackInfo ci) {
        List<RecipeHolder<?>> filtered = this.recipes.values().stream()
                .filter(holder -> !isBlockedCopperRecipe(holder.id().identifier()))
                .toList();

        ImmutableMultimap.Builder<RecipeType<?>, RecipeHolder<?>> byType = ImmutableMultimap.builder();
        ImmutableMap.Builder<ResourceKey<Recipe<?>>, RecipeHolder<?>> byKey = ImmutableMap.builder();

        for (RecipeHolder<?> holder : filtered) {
            byType.put(holder.value().getType(), holder);
            byKey.put(holder.id(), holder);
        }

        this.recipes = RecipeMapAccessor.create(byType.build(), byKey.build());
        this.learnableRecipes = filtered.stream()
                .filter(holder -> !holder.value().isSpecial())
                .collect(Collectors.toUnmodifiableList());
    }

    private static boolean isBlockedCopperRecipe(Identifier id) {
        if (!"minecraft".equals(id.getNamespace())) {
            return false;
        }
        String path = id.getPath();
        return path.equals("copper_sword")
                || path.equals("copper_spear")
                || path.equals("copper_pickaxe")
                || path.equals("copper_axe")
                || path.equals("copper_shovel")
                || path.equals("copper_hoe")
                || path.equals("copper_helmet")
                || path.equals("copper_chestplate")
                || path.equals("copper_leggings")
                || path.equals("copper_boots");
    }
}
