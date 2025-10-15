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

public abstract class SeekfluidFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> SeuLobatosModFluidTypes.SEEKFLUID_TYPE.get(), () -> SeuLobatosModFluids.SEEKFLUID.get(), () -> SeuLobatosModFluids.FLOWING_SEEKFLUID.get())
			.explosionResistance(100f).tickRate(20).bucket(() -> SeuLobatosModItems.SEEKFLUID_BUCKET.get()).block(() -> (LiquidBlock) SeuLobatosModBlocks.SEEKFLUID.get());

	private SeekfluidFluid() {
		super(PROPERTIES);
	}

	public static class Source extends SeekfluidFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends SeekfluidFluid {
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