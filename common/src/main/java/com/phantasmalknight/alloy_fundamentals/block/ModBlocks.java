package com.phantasmalknight.alloy_fundamentals.block;

import com.phantasmalknight.alloy_fundamentals.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.function.BiConsumer;

public class ModBlocks {
    public static final ResourceKey<Block> ROSE_GOLD_BLOCK_KEY = ResourceKey.create(
            Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "rose_gold_block"));
    public static final ResourceKey<Item> ROSE_GOLD_BLOCK_ITEM_KEY = ResourceKey.create(
            Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "rose_gold_block"));


    public static final Block ROSE_GOLD_BLOCK = new Block(BlockBehaviour.Properties.of()
            .setId(ROSE_GOLD_BLOCK_KEY)
            .mapColor(MapColor.COLOR_PINK)
            .requiresCorrectToolForDrops()
            .strength(4.0F, 6.0F)
            .sound(BlockSoundSets.METAL));

    public static final Item ROSE_GOLD_BLOCK_ITEM = new BlockItem(ROSE_GOLD_BLOCK, new Item.Properties()
            .useBlockDescriptionPrefix()
            .setId(ROSE_GOLD_BLOCK_ITEM_KEY));

    public static void registerBlocks(BiConsumer<ResourceKey<Block>, Block> registrar) {
        Constants.LOG.info("Registering Mod Blocks for " + Constants.MOD_ID);
        registrar.accept(ModBlocks.ROSE_GOLD_BLOCK_KEY, ModBlocks.ROSE_GOLD_BLOCK);
    }

    public static void registerBlockItems(BiConsumer<ResourceKey<Item>, Item> registrar) {
        registrar.accept(ModBlocks.ROSE_GOLD_BLOCK_ITEM_KEY, ModBlocks.ROSE_GOLD_BLOCK_ITEM);
    }
}
