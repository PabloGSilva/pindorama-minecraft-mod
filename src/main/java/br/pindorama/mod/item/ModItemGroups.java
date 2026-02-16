package br.pindorama.mod.item;


import br.pindorama.mod.Pindorama;
import br.pindorama.mod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import static br.pindorama.mod.item.ModItems.JABUTICABA;

public class ModItemGroups {
    public static void registerModItemGroups() {
        Registry.register(Registries.ITEM_GROUP,
                Identifier.of(Pindorama.MOD_ID, "pindorama"),
                FabricItemGroup.builder().displayName(Text.translatable("itemgroup.pindorama"))
                        .icon(() -> new ItemStack(JABUTICABA)).entries((displayContext, entries) -> {
                            entries.add(JABUTICABA);
                            entries.add(ModBlocks.JABUTICABA_PLANKS);
                        }).build());

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(JABUTICABA);
        });
    }
}
