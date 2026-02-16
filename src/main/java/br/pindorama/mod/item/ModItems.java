package br.pindorama.mod.item;

import br.pindorama.mod.Pindorama;
import br.pindorama.mod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item JABUTICABA = new Item(new Item.Settings());
    public static final Item JABUTICABA_PLANKS = new BlockItem(ModBlocks.JABUTICABA_PLANKS, new Item.Settings());

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM,
                Identifier.of(Pindorama.MOD_ID, name),
                item);
    }

    public static void registerModItems() {
        Pindorama.LOGGER.info("Registering items from Pindorama.");

        registerItem("jabuticaba", JABUTICABA);
        registerItem("jabuticaba_planks", JABUTICABA_PLANKS);
    }
}
