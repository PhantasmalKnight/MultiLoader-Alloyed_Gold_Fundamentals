package com.phantasmalknight.alloy_fundamentals.item;

import com.phantasmalknight.alloy_fundamentals.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.TrimMaterial;

public class ModTrimMaterials {
    public static final ResourceKey<TrimMaterial> ROSE_GOLD =
            ResourceKey.create(Registries.TRIM_MATERIAL,
                    Identifier.fromNamespaceAndPath(Constants.MOD_ID, "rose_gold"));

    public static final TrimMaterial ROSE_GOLD_MATERIAL = new TrimMaterial(
            Identifier.fromNamespaceAndPath(Constants.MOD_ID, "rose_gold"),
            Component.translatable("trim_material.alloy_fundamentals.rose_gold").withColor(0xFF7C7C)
    );

    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        context.register(ROSE_GOLD, ROSE_GOLD_MATERIAL);
    }
}
