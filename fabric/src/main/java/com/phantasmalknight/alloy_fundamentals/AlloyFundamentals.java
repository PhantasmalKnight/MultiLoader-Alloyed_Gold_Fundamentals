package com.phantasmalknight.alloy_fundamentals;

import com.phantasmalknight.alloy_fundamentals.block.ModBlocks;
import com.phantasmalknight.alloy_fundamentals.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

import static com.phantasmalknight.alloy_fundamentals.block.ModBlocks.ROSE_GOLD_BLOCK;
import static com.phantasmalknight.alloy_fundamentals.item.ModItems.*;

public class AlloyFundamentals implements ModInitializer {

    @Override
    public void onInitialize() {
        ModBlocks.registerBlocks((key, block) ->
                Registry.register(BuiltInRegistries.BLOCK, key, block));
        ModBlocks.registerBlockItems((key, item) ->
                Registry.register(BuiltInRegistries.ITEM, key, item));
        ModItems.registerItems((key, item) ->
                Registry.register(BuiltInRegistries.ITEM, key, item));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
                output.insertAfter(Items.GOLD_INGOT, ROSE_GOLD_INGOT);
            });

            CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
                output.insertAfter(Items.GOLD_BLOCK, ROSE_GOLD_BLOCK);
            });

            CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
                output.insertAfter(Items.GOLDEN_SWORD, ROSE_GOLD_SWORD);
                output.insertAfter(Items.GOLDEN_AXE, ROSE_GOLD_AXE);
                output.insertAfter(Items.GOLDEN_SPEAR, ROSE_GOLD_SPEAR);

                output.insertAfter(Items.GOLDEN_BOOTS,
                        ROSE_GOLD_HELMET,
                        ROSE_GOLD_CHESTPLATE,
                        ROSE_GOLD_LEGGINGS,
                        ROSE_GOLD_BOOTS);

                output.insertAfter(Items.GOLDEN_HORSE_ARMOR, ROSE_GOLD_HORSE_ARMOR);
                output.insertAfter(Items.GOLDEN_NAUTILUS_ARMOR, ROSE_GOLD_NAUTILUS_ARMOR);
            });

            CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
                output.insertAfter(Items.GOLDEN_HOE,
                        ROSE_GOLD_PICKAXE,
                        ROSE_GOLD_AXE,
                        ROSE_GOLD_SHOVEL,
                        ROSE_GOLD_HOE);
            });
    }
}
