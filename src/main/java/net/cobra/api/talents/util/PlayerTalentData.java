package net.cobra.api.talents.util;

import net.cobra.api.talents.TalentsAPIMod;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import java.util.HashMap;
import java.util.Map;

public class PlayerTalentData {
    private long lastShieldTime = 0;
    private final Map<Identifier, Integer> talents = new HashMap<>();

    public static final PlayerTalentData instance = new PlayerTalentData();

    public boolean hasTalent(Identifier talentId) {
        return talents.containsKey(talentId);
    }

    public int getTalentLevel(Identifier talentId) {
        return talents.getOrDefault(talentId, 0);
    }

    public void unlockTalent(Identifier talentId, int level) {
        talents.put(talentId, level);
    }

    public void talents$writeTalentData(ValueOutput view) {
        CompoundTag talentNbt = new CompoundTag();
        for (Map.Entry<Identifier, Integer> entry : talents.entrySet()) {
            talentNbt.putInt(entry.getKey().toString(), entry.getValue());
        }
        view.store("TalentData", CompoundTag.CODEC, talentNbt);
        view.putLong("PreviousShieldTime", this.lastShieldTime);
        TalentsAPIMod.LOGGER.info("Saved {} talents", talents.size());
    }

    public void talents$readTalentData(ValueInput view) {
        CompoundTag talentNbt = view.read("TalentData", CompoundTag.CODEC).orElse(new CompoundTag());
        talents.clear();
        for(String key : talentNbt.keySet()) {
            talents.put(Identifier.parse(key), talentNbt.getInt(key).get());
        }
        lastShieldTime = view.getLongOr("PreviousShieldTime", 0);
        TalentsAPIMod.LOGGER.info("Loaded {} talents", talents.size());
    }

//    public static PlayerTalentData getInstance() {
//        return instance;
//    }

    public void copyFrom(PlayerTalentData talentData) {
        this.talents.clear();
        this.talents.putAll(talentData.talents);
    }

    public boolean canActivateShield(long currentTime, int cooldownTicks) {
        return (currentTime - lastShieldTime) >= cooldownTicks;
    }

    public void updateCooldown(long currentTime) {
        this.lastShieldTime = currentTime;
    }
}
