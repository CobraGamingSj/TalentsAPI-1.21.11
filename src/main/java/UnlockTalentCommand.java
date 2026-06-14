//package net.cobra.api.talents.command;
//
//import com.mojang.brigadier.CommandDispatcher;
//import com.mojang.brigadier.arguments.IntegerArgumentType;
//import com.mojang.brigadier.exceptions.CommandSyntaxException;
//import net.cobra.api.talents.command.argument.TalentArgument;
//import net.cobra.api.talents.command.argument.TalentArgumentType;
//import net.cobra.api.talents.event.TalentManager;
//import net.cobra.api.talents.item.ModItems;
//import net.cobra.api.talents.util.Talent;
//import net.minecraft.command.CommandRegistryAccess;
//import net.minecraft.command.argument.EntityArgumentType;
//import net.minecraft.command.permission.PermissionCheck;
//import net.minecraft.item.ItemStack;
//import net.minecraft.server.command.CommandManager;
//import net.minecraft.server.command.ServerCommandSource;
//import net.minecraft.server.network.ServerPlayerEntity;
//import net.minecraft.text.Text;
//
//import java.util.Collection;
//
//public class UnlockTalentCommand {
//
//    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess, CommandManager.RegistrationEnvironment env) {
//        dispatcher.register(
//                CommandManager.literal("unlocktalent")
//                        .requires(CommandManager.requirePermissionLevel(new PermissionCheck.Require(Per)))
//                        .then(
//                                CommandManager.argument("targets", EntityArgumentType.players())
//                                        .then(
//                                                CommandManager.argument("talent", new TalentArgumentType(commandRegistryAccess))
//                                                        .executes(context -> execute(
//                                                                context.getSource(),
//                                                                context.getArgument("talent", TalentArgument.class),
//                                                                EntityArgumentType.getPlayers(context, "targets"),
//                                                                1
//                                                        ))
//                                                        .then(
//                                                                CommandManager.argument("level", IntegerArgumentType.integer(1))
//                                                                        .executes(context -> execute(
//                                                                                context.getSource(),
//                                                                                context.getArgument("talent", TalentArgument.class),
//                                                                                EntityArgumentType.getPlayers(context, "targets"),
//                                                                                IntegerArgumentType.getInteger(context, "level")
//                                                                        ))
//                                                        )
//                                        )
//                        )
//        );
//    }
//
////    private static int execute(ServerCommandSource source, TalentArgument arg, Collection<ServerPlayerEntity> targets, int level) throws CommandSyntaxException {
////        Talent<?> talent = arg.getTalent();
////        if (talent == null) {
////            source.sendError(Text.literal("Talent not found for ID: " + talent.id()));
////            return 0;
////        }
////       for (ServerPlayerEntity player : targets) {
////           Talent<?> prerequisite = talent.prerequisite();
////           if(player.getInventory().contains(new ItemStack(ModItems.TALENT_CRYSTAL))) {
////               if(!TalentManager.hasTalent(player, talent) && TalentManager.hasTalent(player, talent.prerequisite()) || TalentManager.getTalent(talent.id()).requiredLevel() != level) {
////                   if(!TalentManager.hasTalent(player, talent.prerequisite())) {
////                       source.sendError(Text.translatable("commands.unlocktalent.fail.unlockedprerequisite", talent.id().toString(), targets.iterator().next().getDisplayName(), talent.prerequisite().id().toString()));
////                       return 0;
////                   }
////                   TalentManager.unlockTalent(player, talent);
////                   source.sendFeedback(() -> Text.translatable("commands.unlocktalent.success.unlocked", talent.id().toString(), targets.iterator().next().getDisplayName()), true);
////               }
////           } else {
////               source.sendError(Text.translatable("commands.unlocktalent.fail.unlocked", talent.id().toString(), targets.iterator().next().getDisplayName()));
////           }
////           if(prerequisite != null && !TalentManager.hasTalent(player, prerequisite)) {
////               TalentManager.unlockTalent(player, prerequisite);
////           }
////       }
////       return targets.size();
////    }
//
//    private static int execute(ServerCommandSource source, TalentArgument arg, Collection<ServerPlayerEntity> targets, int level) throws CommandSyntaxException {
//        Talent<?> talent = arg.getTalent();
//        if (talent == null) {
//            source.sendError(Text.literal("Invalid or unknown talent."));
//            return 0;
//        }
//
//        for (ServerPlayerEntity player : targets) {
//            Talent<?> prerequisite = talent.prerequisite();
//
//            if (!player.getInventory().contains(new ItemStack(ModItems.TALENT_CRYSTAL))) {
//                source.sendError(Text.translatable(
//                        "commands.unlocktalent.fail.unlocked",
//                        talent.id().toString(),
//                        player.getDisplayName()
//                ));
//                continue;
//            }
//
//            if (prerequisite == null) {
//                TalentManager.unlockTalent(player, talent);
//                source.sendFeedback(() -> Text.translatable(
//                        "commands.unlocktalent.success.unlocked",
//                        talent.id().toString(),
//                        player.getDisplayName()
//                ), true);
//                continue;
//            }
//
//            if (!TalentManager.hasTalent(player, prerequisite)) {
//                source.sendError(Text.translatable(
//                        "commands.unlocktalent.fail.unlockedprerequisite",
//                        talent.id().toString(),
//                        player.getDisplayName(),
//                        prerequisite.id().toString()
//                ));
//                continue;
//            }
//
//            if (talent.requiredLevel() > 5) {
//                source.sendError(Text.literal(
//                        "This talent requires level " + talent.requiredLevel()
//                ));
//                continue;
//            }
//
//            if(TalentManager.getTalentLevel(player, prerequisite) >= 5) {
//                TalentManager.unlockTalent(player, talent, level);
//            }
//        }
//
//        return targets.size();
//    }
//}
