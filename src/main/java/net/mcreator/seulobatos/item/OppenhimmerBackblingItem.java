package net.mcreator.seulobatos.item;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.Minecraft;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.client.model.Modeloppenhimmer_layer_1;

import java.util.Map;
import java.util.Collections;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public abstract class OppenhimmerBackblingItem extends ArmorItem {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(100, Map.of(ArmorType.BOOTS, 0, ArmorType.LEGGINGS, 0, ArmorType.CHESTPLATE, 0, ArmorType.HELMET, 0, ArmorType.BODY, 0), 12,
			DeferredHolder.create(Registries.SOUND_EVENT, ResourceLocation.parse("item.crop.plant")), 0f, 0f, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:oppenhimmer_backbling_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.parse("seu_lobatos:oppenhimmer_backbling")));

	@SubscribeEvent
	public static void registerItemExtensions(RegisterClientExtensionsEvent event) {
		event.registerItem(new IClientItemExtensions() {
			@Override
			@OnlyIn(Dist.CLIENT)
			public HumanoidModel getHumanoidArmorModel(ItemStack itemStack, EquipmentClientInfo.LayerType layerType, Model original) {
				return new HumanoidModel(new ModelPart(Collections.emptyList(),
						Map.of("body", new Modeloppenhimmer_layer_1(Minecraft.getInstance().getEntityModels().bakeLayer(Modeloppenhimmer_layer_1.LAYER_LOCATION)).bb_main, "left_arm",
								new Modeloppenhimmer_layer_1(Minecraft.getInstance().getEntityModels().bakeLayer(Modeloppenhimmer_layer_1.LAYER_LOCATION)).bb_main, "right_arm",
								new Modeloppenhimmer_layer_1(Minecraft.getInstance().getEntityModels().bakeLayer(Modeloppenhimmer_layer_1.LAYER_LOCATION)).bb_main, "head",
								new ModelPart(Collections.emptyList(), Map.of("hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()))), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg",
								new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
			}

			@Override
			public ResourceLocation getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, ResourceLocation _default) {
				return ResourceLocation.parse("seu_lobatos:textures/entities/oppenhimer_backbling_layer_1.png");
			}
		}, SeuLobatosModItems.OPPENHIMMER_BACKBLING_CHESTPLATE.get());
	}

	private OppenhimmerBackblingItem(ArmorType type, Item.Properties properties) {
		super(ARMOR_MATERIAL, type, properties);
	}

	public static class Chestplate extends OppenhimmerBackblingItem {
		public Chestplate(Item.Properties properties) {
			super(ArmorType.CHESTPLATE, properties);
		}
	}
}