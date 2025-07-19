package harder.progression.block.rose;

import harder.progression.Harder_progression;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.sound.BlockSoundGroup;

public class RoseBlocks {
        public static final Block ROSE_ORE = registerBlock("rose_ore",
                        new Block(FabricBlockSettings.create()
                                        .strength(4.5f, 3.0f)
                                        .requiresTool()
                                        .sounds(BlockSoundGroup.STONE)));

        public static final Block ROSE_GOLD_BLOCK = registerBlock("rose_gold_block",
                        new Block(FabricBlockSettings.create()
                                        .strength(3.0f, 3.0f)
                                        .requiresTool()
                                        .sounds(BlockSoundGroup.METAL)));

        public static final Block RAW_ROSE_BLOCK = registerBlock("raw_rose_block",
                        new Block(FabricBlockSettings.create()
                                        .strength(3.0f, 3.0f)
                                        .requiresTool()
                                        .sounds(BlockSoundGroup.METAL)));

        public static final Block ROSE_BLOCK = registerBlock("rose_block",
                        new Block(FabricBlockSettings.create()
                                        .strength(45.0f, 20.0f)
                                        .requiresTool()
                                        .sounds(BlockSoundGroup.NETHERITE)));

        public static final Block HARDENED_ROSE_BLOCK = registerBlock("hardened_rose_block",
                        new Block(FabricBlockSettings.create()
                                        .strength(100.0f, 1500.0f)
                                        .requiresTool()
                                        .sounds(BlockSoundGroup.AMETHYST_BLOCK)));

        private static Block registerBlock(String name, Block block) {
                registerBlockItem(name, block);
                return Registry.register(Registries.BLOCK, new Identifier(Harder_progression.MOD_ID, name), block);
        }

        private static Item registerBlockItem(String name, Block block) {
                return Registry.register(Registries.ITEM, new Identifier(Harder_progression.MOD_ID, name),
                                new BlockItem(block, new FabricItemSettings()));
        }

        public static void registerModBlocks() {
                Harder_progression.LOGGER.info("Registering Mod Blocks for " + Harder_progression.MOD_ID);
        }

}
