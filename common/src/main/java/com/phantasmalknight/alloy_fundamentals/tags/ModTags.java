package com.phantasmalknight.alloy_fundamentals.tags;

import com.phantasmalknight.alloy_fundamentals.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> INCORRECT_FOR_ROSE_GOLD_TOOL = createTag("incorrect_for_rose_gold_tool");

        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
        }
    }


    public static class Items {
        public static final TagKey<Item> ROSE_GOLD_REPAIR = createTag("rose_gold_repair");
        public static final TagKey<Item> ROSE_GOLD_ARMOR = createTag("rose_gold_armor");
        public static final TagKey<Item> DISABLED_COPPER_GEAR = createTag("disabled_copper_gear");


        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
        }
    }
}
