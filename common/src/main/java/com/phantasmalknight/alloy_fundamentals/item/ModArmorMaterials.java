package com.phantasmalknight.alloy_fundamentals.item;

import com.phantasmalknight.alloy_fundamentals.Constants;
import com.phantasmalknight.alloy_fundamentals.tags.ModTags;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Util;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.trim.TrimMaterial;

import java.util.EnumMap;

public class ModArmorMaterials {
    public static final ResourceKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY =
            ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));
    public static final ResourceKey<EquipmentAsset> ROSE_GOLD_KEY =
            ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "rose_gold"));

    public static final ResourceKey<TrimMaterial> ROSE_GOLD_TRIM_MATERIAL =
            ResourceKey.create(Registries.TRIM_MATERIAL, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "rose_gold"));

    public static final ArmorMaterial ROSE_GOLD_ARMOR_MATERIAL = new ArmorMaterial(22
    ,
            Util.make(new EnumMap<>(ArmorType.class), map -> {
                map.put(ArmorType.HELMET, 2);
                map.put(ArmorType.CHESTPLATE, 6);
                map.put(ArmorType.LEGGINGS, 5);
                map.put(ArmorType.BOOTS, 2);
                map.put(ArmorType.BODY, 9);
            }),
            18,
            SoundEvents.ARMOR_EQUIP_GOLD,
            1.0f,
            0.0f,
            ModTags.Items.ROSE_GOLD_REPAIR,
            ROSE_GOLD_KEY
    );
}
