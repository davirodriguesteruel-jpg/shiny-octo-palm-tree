/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.seulobatos.client.gui.WinrarScreen;
import net.mcreator.seulobatos.client.gui.WastedrumguiScreen;
import net.mcreator.seulobatos.client.gui.UpgradedSkibiditrixGuiScreen;
import net.mcreator.seulobatos.client.gui.TrashcanGUIScreen;
import net.mcreator.seulobatos.client.gui.TraindragonguiScreen;
import net.mcreator.seulobatos.client.gui.SkibidizillairaipsGUIScreen;
import net.mcreator.seulobatos.client.gui.ShopeetotemguiScreen;
import net.mcreator.seulobatos.client.gui.ShopeeScreen;
import net.mcreator.seulobatos.client.gui.SeuLobatosMercyGUIScreen;
import net.mcreator.seulobatos.client.gui.SamSkibidiGuiScreen;
import net.mcreator.seulobatos.client.gui.SARGScreen;
import net.mcreator.seulobatos.client.gui.QuantumPCGUIScreen;
import net.mcreator.seulobatos.client.gui.ProcuraempregoguiScreen;
import net.mcreator.seulobatos.client.gui.PagarScreen;
import net.mcreator.seulobatos.client.gui.OperatorswordGUIScreen;
import net.mcreator.seulobatos.client.gui.MesafranjasGUIScreen;
import net.mcreator.seulobatos.client.gui.MegafoneguiScreen;
import net.mcreator.seulobatos.client.gui.MapedinoguiScreen;
import net.mcreator.seulobatos.client.gui.ManualdomundotutorialSLTFSScreen;
import net.mcreator.seulobatos.client.gui.ManualdomundoGUIScreen;
import net.mcreator.seulobatos.client.gui.MDMshopeeScreen;
import net.mcreator.seulobatos.client.gui.MDMseulobatossummonerScreen;
import net.mcreator.seulobatos.client.gui.MDMkinderbazukaScreen;
import net.mcreator.seulobatos.client.gui.LobatosairlinesScreen;
import net.mcreator.seulobatos.client.gui.LigacaodoskibratossaurossamskibidiScreen;
import net.mcreator.seulobatos.client.gui.LicaodecasaplusguiScreen;
import net.mcreator.seulobatos.client.gui.JeffactualshopScreen;
import net.mcreator.seulobatos.client.gui.InterdimensionaltravelGUIScreen;
import net.mcreator.seulobatos.client.gui.InterBallisticMissileGuiScreen;
import net.mcreator.seulobatos.client.gui.GhastCargaGuiScreen;
import net.mcreator.seulobatos.client.gui.GeladeiraguiScreen;
import net.mcreator.seulobatos.client.gui.FranjinhaTuboGuiScreen;
import net.mcreator.seulobatos.client.gui.DebugGUIScreen;
import net.mcreator.seulobatos.client.gui.DebugDeletingGuiScreen;
import net.mcreator.seulobatos.client.gui.CoolguiGuiScreen;
import net.mcreator.seulobatos.client.gui.CoisascaseirasGUIScreen;
import net.mcreator.seulobatos.client.gui.CaptchaScreen;
import net.mcreator.seulobatos.client.gui.BreakfromtheadsScreen;
import net.mcreator.seulobatos.client.gui.BombanuclearcaseiraScreen;
import net.mcreator.seulobatos.client.gui.ATMguiScreen;
import net.mcreator.seulobatos.client.gui.AProfeciaScreen;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SeuLobatosModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(SeuLobatosModMenus.SAM_SKIBIDI_GUI.get(), SamSkibidiGuiScreen::new);
		event.register(SeuLobatosModMenus.QUANTUM_PCGUI.get(), QuantumPCGUIScreen::new);
		event.register(SeuLobatosModMenus.INTERDIMENSIONALTRAVEL_GUI.get(), InterdimensionaltravelGUIScreen::new);
		event.register(SeuLobatosModMenus.BREAKFROMTHEADS.get(), BreakfromtheadsScreen::new);
		event.register(SeuLobatosModMenus.WINRAR.get(), WinrarScreen::new);
		event.register(SeuLobatosModMenus.MEGAFONEGUI.get(), MegafoneguiScreen::new);
		event.register(SeuLobatosModMenus.OPERATORSWORD_GUI.get(), OperatorswordGUIScreen::new);
		event.register(SeuLobatosModMenus.MESAFRANJAS_GUI.get(), MesafranjasGUIScreen::new);
		event.register(SeuLobatosModMenus.SKIBIDIZILLAIRAIPS_GUI.get(), SkibidizillairaipsGUIScreen::new);
		event.register(SeuLobatosModMenus.SHOPEE.get(), ShopeeScreen::new);
		event.register(SeuLobatosModMenus.LIGACAODOSKIBRATOSSAUROSSAMSKIBIDI.get(), LigacaodoskibratossaurossamskibidiScreen::new);
		event.register(SeuLobatosModMenus.LOBATOSAIRLINES.get(), LobatosairlinesScreen::new);
		event.register(SeuLobatosModMenus.PROCURAEMPREGOGUI.get(), ProcuraempregoguiScreen::new);
		event.register(SeuLobatosModMenus.DEBUG_GUI.get(), DebugGUIScreen::new);
		event.register(SeuLobatosModMenus.GELADEIRAGUI.get(), GeladeiraguiScreen::new);
		event.register(SeuLobatosModMenus.SHOPEETOTEMGUI.get(), ShopeetotemguiScreen::new);
		event.register(SeuLobatosModMenus.MANUALDOMUNDOTUTORIAL_SLTFS.get(), ManualdomundotutorialSLTFSScreen::new);
		event.register(SeuLobatosModMenus.MD_MSEULOBATOSSUMMONER.get(), MDMseulobatossummonerScreen::new);
		event.register(SeuLobatosModMenus.MANUALDOMUNDO_GUI.get(), ManualdomundoGUIScreen::new);
		event.register(SeuLobatosModMenus.SARG.get(), SARGScreen::new);
		event.register(SeuLobatosModMenus.MD_MKINDERBAZUKA.get(), MDMkinderbazukaScreen::new);
		event.register(SeuLobatosModMenus.BOMBANUCLEARCASEIRA.get(), BombanuclearcaseiraScreen::new);
		event.register(SeuLobatosModMenus.COISASCASEIRAS_GUI.get(), CoisascaseirasGUIScreen::new);
		event.register(SeuLobatosModMenus.CAPTCHA.get(), CaptchaScreen::new);
		event.register(SeuLobatosModMenus.MD_MSHOPEE.get(), MDMshopeeScreen::new);
		event.register(SeuLobatosModMenus.MAPEDINOGUI.get(), MapedinoguiScreen::new);
		event.register(SeuLobatosModMenus.WASTEDRUMGUI.get(), WastedrumguiScreen::new);
		event.register(SeuLobatosModMenus.DEBUG_DELETING_GUI.get(), DebugDeletingGuiScreen::new);
		event.register(SeuLobatosModMenus.A_PROFECIA.get(), AProfeciaScreen::new);
		event.register(SeuLobatosModMenus.JEFFACTUALSHOP.get(), JeffactualshopScreen::new);
		event.register(SeuLobatosModMenus.TRASHCAN_GUI.get(), TrashcanGUIScreen::new);
		event.register(SeuLobatosModMenus.LICAODECASAPLUSGUI.get(), LicaodecasaplusguiScreen::new);
		event.register(SeuLobatosModMenus.SEU_LOBATOS_MERCY_GUI.get(), SeuLobatosMercyGUIScreen::new);
		event.register(SeuLobatosModMenus.PAGAR.get(), PagarScreen::new);
		event.register(SeuLobatosModMenus.GHAST_CARGA_GUI.get(), GhastCargaGuiScreen::new);
		event.register(SeuLobatosModMenus.COOLGUI_GUI.get(), CoolguiGuiScreen::new);
		event.register(SeuLobatosModMenus.INTER_BALLISTIC_MISSILE_GUI.get(), InterBallisticMissileGuiScreen::new);
		event.register(SeuLobatosModMenus.UPGRADED_SKIBIDITRIX_GUI.get(), UpgradedSkibiditrixGuiScreen::new);
		event.register(SeuLobatosModMenus.TRAINDRAGONGUI.get(), TraindragonguiScreen::new);
		event.register(SeuLobatosModMenus.FRANJINHA_TUBO_GUI.get(), FranjinhaTuboGuiScreen::new);
		event.register(SeuLobatosModMenus.AT_MGUI.get(), ATMguiScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}