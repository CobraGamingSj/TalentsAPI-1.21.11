package net.cobra.talents;

import net.cobra.talents.event.TalentManager;
import net.cobra.talents.item.ModItems;
import net.cobra.talents.util.Talent;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TalentsMod implements ModInitializer {
	public static final String MOD_ID = "talents-api";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
	public void onInitialize() {

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.addAfter(Items.NETHER_STAR, ModItems.TALENT_CRYSTAL);
        });

		AttackEntityCallback.EVENT.register((playerEntity, world, hand, entity, entityHitResult) -> {
			if(!(entity instanceof LivingEntity target)) return ActionResult.PASS;
			if(playerEntity.getMainHandStack().isIn(ItemTags.SWORDS)){
				for (Talent t : TalentManager.getAllTalents()) {
					if (TalentManager.hasTalent(playerEntity, t)) {
						int lvl = TalentManager.getTalentLevel(playerEntity, t);
						t.effect().apply(playerEntity, target, lvl);
					}
				}
			}
			return ActionResult.PASS;
		});

		ServerPlayConnectionEvents.JOIN.register(((serverPlayNetworkHandler, packetSender, minecraftServer) -> {
			ServerPlayerEntity player = serverPlayNetworkHandler.getPlayer();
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