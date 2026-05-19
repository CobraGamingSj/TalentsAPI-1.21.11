package net.cobra.talents.util;

import net.cobra.talents.TalentsMod;
import net.cobra.talents.effect.TalentEffect;
import net.minecraft.util.Identifier;

/**
 * @param prerequisite  Previous talent needed
 * @param requiredLevel Level required to unlock
 */
public record Talent<E extends TalentEffect>(Identifier id, Talent<? extends TalentEffect> prerequisite, int requiredLevel, E effect,
                     int buttonIndex) {
    public <P extends TalentEffect> Talent(String id, Talent<P> prerequisite, int requiredLevel, E effect, int buttonIndex) {
        this(Identifier.of(TalentsMod.MOD_ID, id), prerequisite, requiredLevel, effect, buttonIndex);
    }

    public static <E extends TalentEffect> Talent<E> root(String name, E effect, int buttonIndex) {
        return new Talent<>(name, null, 0, effect, buttonIndex);
    }

    public static <P extends TalentEffect, E extends TalentEffect> Talent<E>
    ofAttack(String name, Talent<P> prerequisite, E effect, int buttonIndex) {
        return new Talent<E>(name, prerequisite, 5, effect, buttonIndex);
    }

    public static <P extends TalentEffect, E extends TalentEffect> Talent<E>
    ofDefense(String name, Talent<P> prerequisite, E effect, int buttonIndex) {
        return new Talent<E>(name, prerequisite, 5, effect, buttonIndex);
    }

}
