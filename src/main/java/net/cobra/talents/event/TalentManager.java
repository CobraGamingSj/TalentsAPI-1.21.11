package net.cobra.talents.event;

import net.cobra.talents.item.ModItems;
import net.cobra.talents.util.PlayerEntityAccessor;
import net.cobra.talents.util.PlayerTalentData;
import net.cobra.talents.util.Talent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

public class TalentManager {
    private static final Map<Identifier, Talent<?>> TALENTS = new HashMap<>();

    public static void registerTalents(Talent<?>... talents) {
        for (Talent<?> t : talents) {
            TALENTS.put(t.id(), t);
        }
    }

    public static Talent<?> getTalent(Identifier id) {
        return TALENTS.get(id);
    }

    public static Identifier getPrerequisiteTalent(Talent<?> talent) {
        Talent<?> prerequisite = talent.prerequisite();
        if(prerequisite == null) return null;
        return prerequisite.id();
    }

    public static Iterable<Talent<?>> getAllTalents() {
        return TALENTS.values();
    }

    public static void unlockTalent(PlayerEntity player, Talent<?> talent, int desiredLevel) {
        PlayerTalentData data = ((PlayerEntityAccessor) player).getTalentData();
        Identifier id = talent.id();
        int nextLevel = Math.min(desiredLevel, 10); // Or your max level constant
        data.unlockTalent(id, nextLevel);
        talent.effect().apply(player, null, nextLevel);
        player.sendMessage(Text.literal("Unlocked new talent " + id + ", current level " + nextLevel), false);
    }

    public static void unlockTalent(PlayerEntity player, Talent<?> talent) {
       PlayerTalentData data = ((PlayerEntityAccessor) player).getTalentData();
       Identifier id = talent.id();
       int currentLevel = data.getTalentLevel(id);
       int nextLevel = currentLevel + 1;

       int requiredCrystals = 1;

       if(currentLevel >= 10) {
           player.sendMessage(Text.literal("This talent is already at max level!").formatted(Formatting.YELLOW), false);
           return;
       }

       int count = countItem(player);
       if(count < requiredCrystals) {
           player.sendMessage(Text.literal("Not enough crystals to unlock " + id), false);
           return;
       }

        Identifier prerequisite = getPrerequisiteTalent(talent);

        if(prerequisite != null && data.getTalentLevel(prerequisite) == 0) {
            player.sendMessage(Text.literal("Please unlock previous talent " + prerequisite).formatted(Formatting.RED), false);
            return;
        }

            removeItems(player, requiredCrystals);
            data.unlockTalent(id, nextLevel);
            talent.effect().apply(player, null, nextLevel);

            player.sendMessage(Text.literal("Unlocked new talent " + id + ", current level " + nextLevel), false);
    }

    public static void applyAllTalentEffects(PlayerEntity player) {
        for(Talent<?> t :  TALENTS.values()) {
            if(hasTalent(player, t)) {
                int lvl = getTalentLevel(player, t);
                t.effect().apply(player, null, lvl);
            }
        }
    }

    private static void removeItems(PlayerEntity player, int amount) {
        for(int i = 0; i < player.getInventory().size() && amount > 0; i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if(stack.isOf(ModItems.TALENT_CRYSTAL)) {
                int toRemove = Math.min(amount, stack.getCount());
                stack.decrement(toRemove);
                amount -= toRemove;
            }
        }
    }

    private static int countItem(PlayerEntity player) {
        int total = 0;
        for(ItemStack stack : player.getInventory().getMainStacks()) {
            if(stack.isOf(ModItems.TALENT_CRYSTAL)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    public static boolean hasTalent(PlayerEntity player, Talent<?> talent) {
        PlayerTalentData data = ((PlayerEntityAccessor) player).getTalentData();
        return data.hasTalent(talent.id());
    }
    public static int getTalentLevel(PlayerEntity player, Talent<?> talent) {
        return ((PlayerEntityAccessor) player).getTalentData().getTalentLevel(talent.id());
    }
}
