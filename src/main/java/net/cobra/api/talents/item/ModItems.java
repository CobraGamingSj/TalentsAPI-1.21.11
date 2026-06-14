package net.cobra.api.talents.item;

import net.cobra.api.talents.TalentsAPIMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {

    public static final Item TALENT_CRYSTAL = register("talent_crystal", new Item(new Item.Properties()
            .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TalentsAPIMod.MOD_ID, "talent_crystal"))).rarity(Rarity.UNCOMMON).fireResistant().stacksTo(32)));

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TalentsAPIMod.MOD_ID, name), item);
    }

    public static void register() {

    }
}
