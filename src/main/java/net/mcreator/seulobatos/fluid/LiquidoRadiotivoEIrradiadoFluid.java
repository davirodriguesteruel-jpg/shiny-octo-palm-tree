package net.mcreator.seulobatos.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ParticleOptions;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.init.SeuLobatosModFluids;
import net.mcreator.seulobatos.init.SeuLobatosModFluidTypes;
import net.mcreator.seulobatos.init.SeuLobatosModBlocks;

public abstract class LiquidoRadiotivoEIrradiadoFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> SeuLobatosModFluidTypes.LIQUIDO_RADIOTIVO_E_IRRADIADO_TYPE.get(), () -> SeuLobatosModFluids.LIQUIDO_RADIOTIVO_E_IRRADIADO.get(),
			() -> SeuLobatosModFluids.FLOWING_LIQUIDO_RADIOTIVO_E_IRRADIADO.get()).explosionResistance(100f).bucket(() -> SeuLobatosModItems.LIQUIDO_RADIOTIVO_E_IRRADIADO_BUCKET.get())
			.block(() -> (LiquidBlock) SeuLobatosModBlocks.LIQUIDO_RADIOTIVO_E_IRRADIADO.get());

	private LiquidoRadiotivoEIrradiadoFluid() {
		super(PROPERTIES);
	}

	@Override
	public ParticleOptions getDripParticle() {
		return ParticleTypes.CLOUD;
	}

	public static class Source extends LiquidoRadiotivoEIrradiadoFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends LiquidoRadiotivoEIrradiadoFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}