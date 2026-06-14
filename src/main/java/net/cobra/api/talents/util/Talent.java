package net.cobra.api.talents.util;

import net.cobra.api.talents.TalentsAPIMod;
import net.cobra.api.talents.effect.TalentEffect;
import net.minecraft.resources.Identifier;

/**
 * @param prerequisite  Previous talent needed
 * @param requiredLevel Level required to unlock
 */
public record Talent<E extends TalentEffect>(Identifier id, Talent<? extends TalentEffect> prerequisite, int requiredLevel, E effect,
                     int buttonIndex) {
    public <P extends TalentEffect> Talent(String id, Talent<P> prerequisite, int requiredLevel, E effect, int buttonIndex) {
        this(Identifier.fromNamespaceAndPath(TalentsAPIMod.MOD_ID, id), prerequisite, requiredLevel, effect, buttonIndex);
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
