//package net.cobra.api.talents.command.argument;
//
//import com.mojang.brigadier.StringReader;
//import com.mojang.brigadier.arguments.ArgumentType;
//import com.mojang.brigadier.context.CommandContext;
//import com.mojang.brigadier.exceptions.CommandSyntaxException;
//import com.mojang.brigadier.suggestion.Suggestions;
//import com.mojang.brigadier.suggestion.SuggestionsBuilder;
//import net.cobra.api.talents.event.TalentManager;
//import net.cobra.api.talents.util.Talent;
//import net.minecraft.command.CommandRegistryAccess;
//import net.minecraft.util.Identifier;
//
//import java.util.concurrent.CompletableFuture;
//
//public class TalentArgumentType implements ArgumentType<TalentArgument> {
//    private final TalentStringReader reader;
//
//    public TalentArgumentType(CommandRegistryAccess access) {
//        this.reader = new TalentStringReader(access);
//    }
//
//    @Override
//    public TalentArgument parse(StringReader stringReader) throws CommandSyntaxException {
//        Identifier id = Identifier.fromCommandInput(stringReader);
//
//        if (id == null) {
//            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(stringReader);
//        }
//
//        Talent<?> talent = TalentManager.getTalent(id);
//        if (talent == null) {
//            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(stringReader);
//        }
//
//        return new TalentArgument(talent, 1, talent.effect());
//    }
//
//
//    @Override
//    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
//        for (Talent<?> t : TalentManager.getAllTalents()) {
//            builder.suggest(t.id().toString());
//        }
//        return builder.buildFuture();
//    }
//}
