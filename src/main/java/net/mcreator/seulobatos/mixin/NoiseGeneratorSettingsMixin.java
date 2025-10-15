package net.mcreator.seulobatos.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.Holder;

import net.mcreator.seulobatos.init.SeuLobatosModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements SeuLobatosModBiomes.SeuLobatosModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> seu_lobatos_dimensionTypeReference;

	@WrapMethod(method = "surfaceRule")
	public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
		SurfaceRules.RuleSource retval = original.call();
		if (this.seu_lobatos_dimensionTypeReference != null) {
			retval = SeuLobatosModBiomes.adaptSurfaceRule(retval, this.seu_lobatos_dimensionTypeReference);
		}
		return retval;
	}

	@Override
	public void setseu_lobatosDimensionTypeReference(Holder<DimensionType> dimensionType) {
		this.seu_lobatos_dimensionTypeReference = dimensionType;
	}
}