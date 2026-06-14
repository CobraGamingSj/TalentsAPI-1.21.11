package net.cobra.api.talents.util;

import net.cobra.api.talents.TalentsAPIMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;

public class ModTags {

    public static final TagKey<MobEffect> HARMFUL_EFFECTS = TagKey.create(Registries.MOB_EFFECT, Identifier.fromNamespaceAndPath(TalentsAPIMod.MOD_ID, "harmful"));

}
