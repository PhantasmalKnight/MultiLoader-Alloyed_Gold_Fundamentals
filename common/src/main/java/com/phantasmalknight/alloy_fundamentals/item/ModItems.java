package com.phantasmalknight.alloy_fundamentals.item;

import com.phantasmalknight.alloy_fundamentals.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class ModItems {
    protected static final Map<ResourceKey<Item>, Item> ITEMS = new LinkedHashMap<>();

    public static final Item ROSE_GOLD_NUGGET =
            registerItem("rose_gold_nugget", Item::new);

    public static final Item ROSE_GOLD_INGOT =
            registerItem("rose_gold_ingot",
                    properties -> new Item(properties.trimMaterial(ModTrimMaterials.ROSE_GOLD)));

    public static final Item ROSE_GOLD_SWORD =
            registerItem("rose_gold_sword", properties ->
                    new Item(properties.sword(ModToolMaterials.ROSE_GOLD,
                            3.0F,
                            -2.4F)));
    public static final Item ROSE_GOLD_PICKAXE =
            registerItem("rose_gold_pickaxe", properties ->
                    new Item(properties.pickaxe(ModToolMaterials.ROSE_GOLD,
                            1.0F,
                            -2.8F)));
    public static final Item ROSE_GOLD_AXE =
            registerItem("rose_gold_axe", properties ->
                    new Item(properties.axe(ModToolMaterials.ROSE_GOLD,
                            6.0F,
                            -3.1F)));
    public static final Item ROSE_GOLD_SHOVEL =
            registerItem("rose_gold_shovel", properties ->
                    new Item(properties.shovel(ModToolMaterials.ROSE_GOLD,
                            1.5F,
                            -3.0F)));
    public static final Item ROSE_GOLD_HOE =
            registerItem("rose_gold_hoe", properties ->
                    new Item(properties.hoe(ModToolMaterials.ROSE_GOLD,
                            -2.5F,
                            -1.0F)));
    public static final Item ROSE_GOLD_SPEAR =
            registerItem("rose_gold_spear", properties ->
                    new Item(properties.spear(ModToolMaterials.ROSE_GOLD,
                            0.95F,
                            0.95F,
                            0.6F,
                            2.5F,
                            8.0F,
                            6.75F,
                            5.1F,
                            11.25F,
                            4.6F)));
    public static final Item ROSE_GOLD_HELMET =
            registerItem("rose_gold_helmet", properties ->
                    new Item(properties.humanoidArmor(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item ROSE_GOLD_CHESTPLATE =
            registerItem("rose_gold_chestplate", properties ->
                    new Item(properties.humanoidArmor(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item ROSE_GOLD_LEGGINGS =
            registerItem("rose_gold_leggings", properties ->
                    new Item(properties.humanoidArmor(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item ROSE_GOLD_BOOTS =
            registerItem("rose_gold_boots", properties ->
                    new Item(properties.humanoidArmor(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.BOOTS)));

    public static final Item ROSE_GOLD_HORSE_ARMOR =
            registerItem("rose_gold_horse_armor", properties ->
                    new Item(properties.horseArmor(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL)));
    public static final Item ROSE_GOLD_NAUTILUS_ARMOR =
            registerItem("rose_gold_nautilus_armor", properties ->
                    new Item(properties.nautilusArmor(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL)));


    private static Item registerItem(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
        Item item = factory.apply(new Item.Properties().setId(key));
        ITEMS.put(key, item);
        return item;
    }

    public static void registerItems(BiConsumer<ResourceKey<Item>, Item> registrar) {
        Constants.LOG.info("Registering Mod Items for " + Constants.MOD_ID);
        ITEMS.forEach(registrar);
    }
}
