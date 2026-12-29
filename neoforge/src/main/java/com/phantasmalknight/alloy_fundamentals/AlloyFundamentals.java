package com.phantasmalknight.alloy_fundamentals;

import com.phantasmalknight.alloy_fundamentals.block.ModBlocks;
import com.phantasmalknight.alloy_fundamentals.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import static com.phantasmalknight.alloy_fundamentals.block.ModBlocks.ROSE_GOLD_BLOCK;
import static com.phantasmalknight.alloy_fundamentals.item.ModItems.*;

@Mod(Constants.MOD_ID)
public class AlloyFundamentals {

    public AlloyFundamentals(IEventBus eventBus) {
        eventBus.addListener(this::onRegister);
        eventBus.addListener(this::buildCreativeTab);
    }

    private void onRegister(RegisterEvent event) {
        event.register(Registries.BLOCK, helper ->
                ModBlocks.registerBlocks(helper::register));
        event.register(Registries.ITEM, helper -> {
            ModBlocks.registerBlockItems(helper::register);
            ModItems.registerItems(helper::register);
        });
    }

    private void buildCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            insertAfter(event, Items.GOLD_INGOT, ROSE_GOLD_INGOT);
            insertAfter(event, Items.GOLD_NUGGET, ROSE_GOLD_NUGGET);
        } else if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            insertAfter(event, Items.GOLD_BLOCK, ROSE_GOLD_BLOCK);
        } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            insertAfter(event, Items.GOLDEN_SWORD, ROSE_GOLD_SWORD);
            insertAfter(event, Items.GOLDEN_AXE, ROSE_GOLD_AXE);
            insertAfter(event, Items.GOLDEN_SPEAR, ROSE_GOLD_SPEAR);

            insertAfter(event, Items.GOLDEN_BOOTS,
                    ROSE_GOLD_HELMET,
                    ROSE_GOLD_CHESTPLATE,
                    ROSE_GOLD_LEGGINGS,
                    ROSE_GOLD_BOOTS);

            insertAfter(event, Items.GOLDEN_HORSE_ARMOR, ROSE_GOLD_HORSE_ARMOR);
            insertAfter(event, Items.GOLDEN_NAUTILUS_ARMOR, ROSE_GOLD_NAUTILUS_ARMOR);
        } else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            insertAfter(event, Items.GOLDEN_HOE,
                    ROSE_GOLD_PICKAXE,
                    ROSE_GOLD_AXE,
                    ROSE_GOLD_SHOVEL,
                    ROSE_GOLD_HOE);
        }
    }

    private static void insertAfter(BuildCreativeModeTabContentsEvent event, ItemLike anchor, ItemLike... items) {
        ItemLike previous = anchor;
        for (ItemLike item : items) {
            event.insertAfter(new ItemStack(previous),
                    new ItemStack(item),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            previous = item;
        }
    }
}