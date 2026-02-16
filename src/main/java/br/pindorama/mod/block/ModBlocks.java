package br.pindorama.mod.block;

import br.pindorama.mod.Pindorama;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block JABUTICABA_PLANKS = new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS));

    private static Block registerModBlock(String name, Block block) {
        return Registry.register(Registries.BLOCK,
                Identifier.of(Pindorama.MOD_ID, name),
                block);
    }

    public static void registerModBlocks() {
        Pindorama.LOGGER.info("Registering blocks from Pindorama.");

        registerModBlock("jabuticaba_planks", JABUTICABA_PLANKS);
    }
}
