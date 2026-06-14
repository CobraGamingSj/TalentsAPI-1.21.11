package net.cobra.api.talents.event;

import net.cobra.api.talents.item.ModItems;
import net.cobra.api.talents.util.PlayerEntityAccessor;
import net.cobra.api.talents.util.PlayerTalentData;
import net.cobra.api.talents.util.Talent;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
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

    public static void unlockTalent(Player player, Talent<?> talent, int desiredLevel) {
        PlayerTalentData data = ((PlayerEntityAccessor) player).getTalentData();
        Identifier id = talent.id();
        int nextLevel = Math.min(desiredLevel, 10); // Or your max level constant
        data.unlockTalent(id, nextLevel);
        talent.effect().apply(player, null, nextLevel);
        player.sendSystemMessage(Component.literal("Unlocked new talent " + id + ", current level " + nextLevel));
    }

    public static void unlockTalent(Player player, Talent<?> talent) {
       PlayerTalentData data = ((PlayerEntityAccessor) player).getTalentData();
       Identifier id = talent.id();
       int currentLevel = data.getTalentLevel(id);
       int nextLevel = currentLevel + 1;

       int requiredCrystals = 1;

       if(currentLevel >= 10) {
           player.sendSystemMessage(Component.literal("This talent is already at max level!").withStyle(ChatFormatting.YELLOW));
           return;
       }

       int count = countItem(player);
       if(count < requiredCrystals) {
           player.sendSystemMessage(Component.literal("Not enough crystals to unlock " + id));
           return;
       }

        Identifier prerequisite = getPrerequisiteTalent(talent);

        if(prerequisite != null && data.getTalentLevel(prerequisite) == 0) {
            player.sendSystemMessage(Component.literal("Please unlock previous talent " + prerequisite).withStyle(ChatFormatting.RED));
            return;
        }

            removeItems(player, requiredCrystals);
            data.unlockTalent(id, nextLevel);
            talent.effect().apply(player, null, nextLevel);

            player.sendSystemMessage(Component.literal("Unlocked new talent " + id + ", current level " + nextLevel));
    }

    public static void applyAllTalentEffects(Player player) {
        for(Talent<?> t :  TALENTS.values()) {
            if(hasTalent(player, t)) {
                int lvl = getTalentLevel(player, t);
                t.effect().apply(player, null, lvl);
            }
        }
    }

    private static void removeItems(Player player, int amount) {
        for(int i = 0; i < player.getInventory().getContainerSize() && amount > 0; i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if(stack.is(ModItems.TALENT_CRYSTAL)) {
                int toRemove = Math.min(amount, stack.getCount());
                stack.shrink(toRemove);
                amount -= toRemove;
            }
        }
    }

    private static int countItem(Player player) {
        int total = 0;
        for(ItemStack stack : player.getInventory().getNonEquipmentItems()) {
            if(stack.is(ModItems.TALENT_CRYSTAL)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    public static boolean hasTalent(Player player, Talent<?> talent) {
        PlayerTalentData data = ((PlayerEntityAccessor) player).getTalentData();
        return data.hasTalent(talent.id());
    }
    public static int getTalentLevel(Player player, Talent<?> talent) {
        return ((PlayerEntityAccessor) player).getTalentData().getTalentLevel(talent.id());
    }
}
