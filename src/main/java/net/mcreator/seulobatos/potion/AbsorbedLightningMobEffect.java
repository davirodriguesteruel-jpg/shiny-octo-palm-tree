package net.mcreator.seulobatos.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class AbsorbedLightningMobEffect extends MobEffect {
	public AbsorbedLightningMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -1);
	}
}