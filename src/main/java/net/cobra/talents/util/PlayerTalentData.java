package net.cobra.talents.util;

import net.cobra.talents.TalentsMod;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;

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

    public void talents$writeTalentData(WriteView view) {
        NbtCompound talentNbt = new NbtCompound();
        for (Map.Entry<Identifier, Integer> entry : talents.entrySet()) {
            talentNbt.putInt(entry.getKey().toString(), entry.getValue());
        }
        view.put("TalentData", NbtCompound.CODEC, talentNbt);
        view.putLong("PreviousShieldTime", this.lastShieldTime);
        TalentsMod.LOGGER.info("Saved {} talents", talents.size());
    }

    public void talents$readTalentData(ReadView view) {
        NbtCompound talentNbt = view.read("TalentData", NbtCompound.CODEC).orElse(new NbtCompound());
        talents.clear();
        for(String key : talentNbt.getKeys()) {
            talents.put(Identifier.of(key), talentNbt.getInt(key).get());
        }
        lastShieldTime = view.getLong("PreviousShieldTime", 0);
        TalentsMod.LOGGER.info("Loaded {} talents", talents.size());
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
