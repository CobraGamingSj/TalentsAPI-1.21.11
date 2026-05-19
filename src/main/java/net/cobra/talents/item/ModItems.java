package net.cobra.talents.item;

import net.cobra.talents.TalentsMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {

    public static final Item TALENT_CRYSTAL = register("talent_crystal", new Item(new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TalentsMod.MOD_ID, "talent_crystal"))).rarity(Rarity.UNCOMMON).fireproof().maxCount(32)));

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(TalentsMod.MOD_ID, name), item);
    }

    public static void register() {

    }
}
