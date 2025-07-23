package harder.progression;

import harder.progression.block.rose.RoseBlocks;
import harder.progression.item.copper.CopperItems;
import harder.progression.item.diamond.DiamondItems;
import harder.progression.item.rose.RoseItems;
import harder.progression.item.steel.Steelitems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import harder.progression.commands.ModVersionCommand;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HarderProgression implements ModInitializer {
	public static final String MOD_ID = "harder_progression";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		// Register Items
		RoseItems.registerModItems();
		CopperItems.registerModItems();
		DiamondItems.registerModItems();
		Steelitems.registerModItems();
		LOGGER.info("Register Items");

		// Register Blocks
		RoseBlocks.registerModBlocks();
		LOGGER.info("Register Blocks");

		// Register Commands
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			ModVersionCommand.register(dispatcher);
		});
		LOGGER.info("Register Commands");
	}
}