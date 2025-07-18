package harder.progression.item.diamond;

import harder.progression.Harder_progression;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class DiamondItems {
    // Copper
    public static final Item DIAMOND_NUGGET = registerItem("diamond_nugget", new Item(new FabricItemSettings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(Harder_progression.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Harder_progression.LOGGER.info("Registering Mod Items for " + Harder_progression.MOD_ID);

        // Add items to creative inventory
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(DIAMOND_NUGGET);
        });
    }
}
