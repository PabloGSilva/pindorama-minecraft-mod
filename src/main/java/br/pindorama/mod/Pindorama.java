package br.pindorama.mod;

import br.pindorama.mod.block.ModBlocks;
import br.pindorama.mod.item.ModItemGroups;
import br.pindorama.mod.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Pindorama implements ModInitializer {
	public static final String MOD_ID = "pindorama";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
		ModItemGroups.registerModItemGroups();
	}
}