/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.GameRules;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class SeuLobatosModGameRules {
	public static GameRules.Key<GameRules.BooleanValue> DOES_ZEUS_HAVE_BEEF_WITH_MIMOSAS;
	public static GameRules.Key<GameRules.BooleanValue> CHICKENJOCKEY;
	public static GameRules.Key<GameRules.BooleanValue> ATAQUE_CARDIACO_ALEATORIO;
	public static GameRules.Key<GameRules.BooleanValue> YUMMY_BRICKS;

	@SubscribeEvent
	public static void registerGameRules(FMLCommonSetupEvent event) {
		DOES_ZEUS_HAVE_BEEF_WITH_MIMOSAS = GameRules.register("doesZeusHaveBeefWithMimosas", GameRules.Category.MOBS, GameRules.BooleanValue.create(false));
		CHICKENJOCKEY = GameRules.register("cHICKENJOCKEY", GameRules.Category.MOBS, GameRules.BooleanValue.create(false));
		ATAQUE_CARDIACO_ALEATORIO = GameRules.register("ataqueCardiacoAleatorio", GameRules.Category.MISC, GameRules.BooleanValue.create(true));
		YUMMY_BRICKS = GameRules.register("yummyBricks", GameRules.Category.MISC, GameRules.BooleanValue.create(false));
	}
}