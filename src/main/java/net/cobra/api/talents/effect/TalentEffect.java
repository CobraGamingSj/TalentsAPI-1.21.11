package net.cobra.api.talents.effect;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public interface TalentEffect {

    void apply(Player user, @Nullable LivingEntity target, int level);

}

