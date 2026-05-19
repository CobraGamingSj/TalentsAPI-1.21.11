package net.cobra.talents.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.Nullable;

public interface TalentEffect {

    void apply(PlayerEntity user, @Nullable LivingEntity target, int level);

}

