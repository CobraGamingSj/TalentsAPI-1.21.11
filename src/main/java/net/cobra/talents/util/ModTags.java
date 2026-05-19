package net.cobra.talents.util;

import net.cobra.talents.TalentsMod;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {

    public static final TagKey<StatusEffect> HARMFUL_EFFECTS = TagKey.of(RegistryKeys.STATUS_EFFECT, Identifier.of(TalentsMod.MOD_ID, "harmful"));

}
