package harder.progression.item.rose;

import harder.progression.Harder_progression;
import harder.progression.block.rose.RoseBlocks;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class RoseItems {
    // Rose Ores
    public static final Item ROSE_NUGGET = registerItem("rose_nugget", new Item(new FabricItemSettings()));
    public static final Item ROSE_GOLD_INGOT = registerItem("rose_gold_ingot", new Item(new FabricItemSettings()));
    public static final Item ROSE_INGOT = registerItem("rose_ingot", new Item(new FabricItemSettings()));
    public static final Item RAW_ROSE = registerItem("raw_rose", new Item(new FabricItemSettings()));
    public static final Item HARDENED_ROSE = registerItem("hardened_rose", new Item(new FabricItemSettings()));

    // Rose Gold Tools
    public static final Item ROSE_GOLD_PICKAXE = registerItem("rose_gold_pickaxe",
            new PickaxeItem(RoseTools.ROSE_GOLD, 1, -2.8F, new FabricItemSettings()));

    public static final Item HARDENED_ROSE_PICKAXE = registerItem("hardened_rose_pickaxe",
            new PickaxeItem(RoseTools.ROSE_GOLD, 1, -2.8F, new FabricItemSettings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(Harder_progression.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Harder_progression.LOGGER.info("Registering Mod Items for " + Harder_progression.MOD_ID);

        // Add items to creative inventory
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ROSE_GOLD_INGOT);
            entries.add(ROSE_INGOT);
            entries.add(ROSE_NUGGET);
            entries.add(RAW_ROSE);
            entries.add(HARDENED_ROSE);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(ROSE_GOLD_PICKAXE);
            entries.add(HARDENED_ROSE_PICKAXE);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(RoseBlocks.ROSE_ORE);
            entries.add(RoseBlocks.ROSE_GOLD_BLOCK);
            entries.add(RoseBlocks.RAW_ROSE_BLOCK);
            entries.add(RoseBlocks.ROSE_BLOCK);
            entries.add(RoseBlocks.HARDENED_ROSE_BLOCK);
        });

    }

}
