/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.Minecraft;

import net.mcreator.seulobatos.world.inventory.WinrarMenu;
import net.mcreator.seulobatos.world.inventory.WastedrumguiMenu;
import net.mcreator.seulobatos.world.inventory.UpgradedSkibiditrixGuiMenu;
import net.mcreator.seulobatos.world.inventory.TrashcanGUIMenu;
import net.mcreator.seulobatos.world.inventory.TraindragonguiMenu;
import net.mcreator.seulobatos.world.inventory.SkibidizillairaipsGUIMenu;
import net.mcreator.seulobatos.world.inventory.ShopeetotemguiMenu;
import net.mcreator.seulobatos.world.inventory.ShopeeMenu;
import net.mcreator.seulobatos.world.inventory.SeuLobatosMercyGUIMenu;
import net.mcreator.seulobatos.world.inventory.SamSkibidiGuiMenu;
import net.mcreator.seulobatos.world.inventory.SARGMenu;
import net.mcreator.seulobatos.world.inventory.QuantumPCGUIMenu;
import net.mcreator.seulobatos.world.inventory.ProcuraempregoguiMenu;
import net.mcreator.seulobatos.world.inventory.PagarMenu;
import net.mcreator.seulobatos.world.inventory.OperatorswordGUIMenu;
import net.mcreator.seulobatos.world.inventory.MesafranjasGUIMenu;
import net.mcreator.seulobatos.world.inventory.MegafoneguiMenu;
import net.mcreator.seulobatos.world.inventory.MapedinoguiMenu;
import net.mcreator.seulobatos.world.inventory.ManualdomundotutorialSLTFSMenu;
import net.mcreator.seulobatos.world.inventory.ManualdomundoGUIMenu;
import net.mcreator.seulobatos.world.inventory.MDMshopeeMenu;
import net.mcreator.seulobatos.world.inventory.MDMseulobatossummonerMenu;
import net.mcreator.seulobatos.world.inventory.MDMkinderbazukaMenu;
import net.mcreator.seulobatos.world.inventory.LobatosairlinesMenu;
import net.mcreator.seulobatos.world.inventory.LigacaodoskibratossaurossamskibidiMenu;
import net.mcreator.seulobatos.world.inventory.LicaodecasaplusguiMenu;
import net.mcreator.seulobatos.world.inventory.JeffactualshopMenu;
import net.mcreator.seulobatos.world.inventory.InterdimensionaltravelGUIMenu;
import net.mcreator.seulobatos.world.inventory.InterBallisticMissileGuiMenu;
import net.mcreator.seulobatos.world.inventory.GhastCargaGuiMenu;
import net.mcreator.seulobatos.world.inventory.GeladeiraguiMenu;
import net.mcreator.seulobatos.world.inventory.FranjinhaTuboGuiMenu;
import net.mcreator.seulobatos.world.inventory.DebugGUIMenu;
import net.mcreator.seulobatos.world.inventory.DebugDeletingGuiMenu;
import net.mcreator.seulobatos.world.inventory.CoolguiGuiMenu;
import net.mcreator.seulobatos.world.inventory.CoisascaseirasGUIMenu;
import net.mcreator.seulobatos.world.inventory.CaptchaMenu;
import net.mcreator.seulobatos.world.inventory.BreakfromtheadsMenu;
import net.mcreator.seulobatos.world.inventory.BombanuclearcaseiraMenu;
import net.mcreator.seulobatos.world.inventory.ATMguiMenu;
import net.mcreator.seulobatos.world.inventory.AProfeciaMenu;
import net.mcreator.seulobatos.network.MenuStateUpdateMessage;
import net.mcreator.seulobatos.SeuLobatosMod;

import java.util.Map;

public class SeuLobatosModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, SeuLobatosMod.MODID);
	public static final DeferredHolder<MenuType<?>, MenuType<SamSkibidiGuiMenu>> SAM_SKIBIDI_GUI = REGISTRY.register("sam_skibidi_gui", () -> IMenuTypeExtension.create(SamSkibidiGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<QuantumPCGUIMenu>> QUANTUM_PCGUI = REGISTRY.register("quantum_pcgui", () -> IMenuTypeExtension.create(QuantumPCGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<InterdimensionaltravelGUIMenu>> INTERDIMENSIONALTRAVEL_GUI = REGISTRY.register("interdimensionaltravel_gui", () -> IMenuTypeExtension.create(InterdimensionaltravelGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<BreakfromtheadsMenu>> BREAKFROMTHEADS = REGISTRY.register("breakfromtheads", () -> IMenuTypeExtension.create(BreakfromtheadsMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WinrarMenu>> WINRAR = REGISTRY.register("winrar", () -> IMenuTypeExtension.create(WinrarMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MegafoneguiMenu>> MEGAFONEGUI = REGISTRY.register("megafonegui", () -> IMenuTypeExtension.create(MegafoneguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<OperatorswordGUIMenu>> OPERATORSWORD_GUI = REGISTRY.register("operatorsword_gui", () -> IMenuTypeExtension.create(OperatorswordGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MesafranjasGUIMenu>> MESAFRANJAS_GUI = REGISTRY.register("mesafranjas_gui", () -> IMenuTypeExtension.create(MesafranjasGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<SkibidizillairaipsGUIMenu>> SKIBIDIZILLAIRAIPS_GUI = REGISTRY.register("skibidizillairaips_gui", () -> IMenuTypeExtension.create(SkibidizillairaipsGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ShopeeMenu>> SHOPEE = REGISTRY.register("shopee", () -> IMenuTypeExtension.create(ShopeeMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<LigacaodoskibratossaurossamskibidiMenu>> LIGACAODOSKIBRATOSSAUROSSAMSKIBIDI = REGISTRY.register("ligacaodoskibratossaurossamskibidi",
			() -> IMenuTypeExtension.create(LigacaodoskibratossaurossamskibidiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<LobatosairlinesMenu>> LOBATOSAIRLINES = REGISTRY.register("lobatosairlines", () -> IMenuTypeExtension.create(LobatosairlinesMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ProcuraempregoguiMenu>> PROCURAEMPREGOGUI = REGISTRY.register("procuraempregogui", () -> IMenuTypeExtension.create(ProcuraempregoguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<DebugGUIMenu>> DEBUG_GUI = REGISTRY.register("debug_gui", () -> IMenuTypeExtension.create(DebugGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GeladeiraguiMenu>> GELADEIRAGUI = REGISTRY.register("geladeiragui", () -> IMenuTypeExtension.create(GeladeiraguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ShopeetotemguiMenu>> SHOPEETOTEMGUI = REGISTRY.register("shopeetotemgui", () -> IMenuTypeExtension.create(ShopeetotemguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ManualdomundotutorialSLTFSMenu>> MANUALDOMUNDOTUTORIAL_SLTFS = REGISTRY.register("manualdomundotutorial_sltfs", () -> IMenuTypeExtension.create(ManualdomundotutorialSLTFSMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MDMseulobatossummonerMenu>> MD_MSEULOBATOSSUMMONER = REGISTRY.register("md_mseulobatossummoner", () -> IMenuTypeExtension.create(MDMseulobatossummonerMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ManualdomundoGUIMenu>> MANUALDOMUNDO_GUI = REGISTRY.register("manualdomundo_gui", () -> IMenuTypeExtension.create(ManualdomundoGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<SARGMenu>> SARG = REGISTRY.register("sarg", () -> IMenuTypeExtension.create(SARGMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MDMkinderbazukaMenu>> MD_MKINDERBAZUKA = REGISTRY.register("md_mkinderbazuka", () -> IMenuTypeExtension.create(MDMkinderbazukaMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<BombanuclearcaseiraMenu>> BOMBANUCLEARCASEIRA = REGISTRY.register("bombanuclearcaseira", () -> IMenuTypeExtension.create(BombanuclearcaseiraMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CoisascaseirasGUIMenu>> COISASCASEIRAS_GUI = REGISTRY.register("coisascaseiras_gui", () -> IMenuTypeExtension.create(CoisascaseirasGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CaptchaMenu>> CAPTCHA = REGISTRY.register("captcha", () -> IMenuTypeExtension.create(CaptchaMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MDMshopeeMenu>> MD_MSHOPEE = REGISTRY.register("md_mshopee", () -> IMenuTypeExtension.create(MDMshopeeMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<MapedinoguiMenu>> MAPEDINOGUI = REGISTRY.register("mapedinogui", () -> IMenuTypeExtension.create(MapedinoguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<WastedrumguiMenu>> WASTEDRUMGUI = REGISTRY.register("wastedrumgui", () -> IMenuTypeExtension.create(WastedrumguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<DebugDeletingGuiMenu>> DEBUG_DELETING_GUI = REGISTRY.register("debug_deleting_gui", () -> IMenuTypeExtension.create(DebugDeletingGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<AProfeciaMenu>> A_PROFECIA = REGISTRY.register("a_profecia", () -> IMenuTypeExtension.create(AProfeciaMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<JeffactualshopMenu>> JEFFACTUALSHOP = REGISTRY.register("jeffactualshop", () -> IMenuTypeExtension.create(JeffactualshopMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<TrashcanGUIMenu>> TRASHCAN_GUI = REGISTRY.register("trashcan_gui", () -> IMenuTypeExtension.create(TrashcanGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<LicaodecasaplusguiMenu>> LICAODECASAPLUSGUI = REGISTRY.register("licaodecasaplusgui", () -> IMenuTypeExtension.create(LicaodecasaplusguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<SeuLobatosMercyGUIMenu>> SEU_LOBATOS_MERCY_GUI = REGISTRY.register("seu_lobatos_mercy_gui", () -> IMenuTypeExtension.create(SeuLobatosMercyGUIMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<PagarMenu>> PAGAR = REGISTRY.register("pagar", () -> IMenuTypeExtension.create(PagarMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<GhastCargaGuiMenu>> GHAST_CARGA_GUI = REGISTRY.register("ghast_carga_gui", () -> IMenuTypeExtension.create(GhastCargaGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<CoolguiGuiMenu>> COOLGUI_GUI = REGISTRY.register("coolgui_gui", () -> IMenuTypeExtension.create(CoolguiGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<InterBallisticMissileGuiMenu>> INTER_BALLISTIC_MISSILE_GUI = REGISTRY.register("inter_ballistic_missile_gui", () -> IMenuTypeExtension.create(InterBallisticMissileGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<UpgradedSkibiditrixGuiMenu>> UPGRADED_SKIBIDITRIX_GUI = REGISTRY.register("upgraded_skibiditrix_gui", () -> IMenuTypeExtension.create(UpgradedSkibiditrixGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<TraindragonguiMenu>> TRAINDRAGONGUI = REGISTRY.register("traindragongui", () -> IMenuTypeExtension.create(TraindragonguiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<FranjinhaTuboGuiMenu>> FRANJINHA_TUBO_GUI = REGISTRY.register("franjinha_tubo_gui", () -> IMenuTypeExtension.create(FranjinhaTuboGuiMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<ATMguiMenu>> AT_MGUI = REGISTRY.register("at_mgui", () -> IMenuTypeExtension.create(ATMguiMenu::new));

	public interface MenuAccessor {
		Map<String, Object> getMenuState();

		Map<Integer, Slot> getSlots();

		default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
			getMenuState().put(elementType + ":" + name, elementState);
			if (player instanceof ServerPlayer serverPlayer) {
				PacketDistributor.sendToPlayer(serverPlayer, new MenuStateUpdateMessage(elementType, name, elementState));
			} else if (player.level().isClientSide) {
				if (Minecraft.getInstance().screen instanceof SeuLobatosModScreens.ScreenAccessor accessor && needClientUpdate)
					accessor.updateMenuState(elementType, name, elementState);
				PacketDistributor.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
			}
		}

		default <T> T getMenuState(int elementType, String name, T defaultValue) {
			try {
				return (T) getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
			} catch (ClassCastException e) {
				return defaultValue;
			}
		}
	}
}