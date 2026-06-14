package net.cobra.api.talents;

import net.cobra.api.talents.event.TalentManager;
import net.cobra.api.talents.item.ModItems;
import net.cobra.api.talents.util.Talent;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TalentsAPIMod implements ModInitializer {
	public static final String MOD_ID = "talents-api";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
	public void onInitialize() {

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.insertAfter(Items.NETHER_STAR, ModItems.TALENT_CRYSTAL);
        });

		AttackEntityCallback.EVENT.register((playerEntity, world, hand, entity, entityHitResult) -> {
			if(!(entity instanceof LivingEntity target)) return InteractionResult.PASS;
			if(playerEntity.getMainHandItem().is(ItemTags.SWORDS)){
				for (Talent t : TalentManager.getAllTalents()) {
					if (TalentManager.hasTalent(playerEntity, t)) {
						int lvl = TalentManager.getTalentLevel(playerEntity, t);
						t.effect().apply(playerEntity, target, lvl);
					}
				}
			}
			return InteractionResult.PASS;
		});

		ServerPlayConnectionEvents.JOIN.register(((serverPlayNetworkHandler, packetSender, minecraftServer) -> {
			ServerPlayer player = serverPlayNetworkHandler.getPlayer();
			TalentManager.applyAllTalentEffects(player);
		}));
		ModItems.register();

//        CommandRegistrationCallback.EVENT.register(UnlockTalentCommand::register);
//
//        ArgumentTypeRegistry.registerArgumentType(
//                Identifier.of(MOD_ID, "talent"),
//                TalentArgumentType.class,
//                ConstantArgumentSerializer.of(TalentArgumentType::new)
//        );
	}
}