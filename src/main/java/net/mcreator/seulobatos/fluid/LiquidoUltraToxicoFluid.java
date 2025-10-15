package net.mcreator.seulobatos.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.init.SeuLobatosModFluids;
import net.mcreator.seulobatos.init.SeuLobatosModFluidTypes;
import net.mcreator.seulobatos.init.SeuLobatosModBlocks;

public abstract class LiquidoUltraToxicoFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> SeuLobatosModFluidTypes.LIQUIDO_ULTRA_TOXICO_TYPE.get(), () -> SeuLobatosModFluids.LIQUIDO_ULTRA_TOXICO.get(),
			() -> SeuLobatosModFluids.FLOWING_LIQUIDO_ULTRA_TOXICO.get()).explosionResistance(100f).bucket(() -> SeuLobatosModItems.LIQUIDO_ULTRA_TOXICO_BUCKET.get()).block(() -> (LiquidBlock) SeuLobatosModBlocks.LIQUIDO_ULTRA_TOXICO.get());

	private LiquidoUltraToxicoFluid() {
		super(PROPERTIES);
	}

	public static class Source extends LiquidoUltraToxicoFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends LiquidoUltraToxicoFluid {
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