package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class OneByOneLegoPieceBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (!((world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x, y - 1, z), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x + 1, y - 1, z), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x - 1, y - 1, z), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x, y - 1, z - 1), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x, y - 1, z + 1), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x + 1, y - 1, z + 1))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x + 1, y - 1, z + 1))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x + 1, y - 1, z + 1), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x - 1, y - 1, z + 1))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x - 1, y - 1, z + 1))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x - 1, y - 1, z + 1), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x - 1, y - 1, z - 1))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x - 1, y - 1, z - 1))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x - 1, y - 1, z - 1), false);
		}
		if (!((world.getBlockState(BlockPos.containing(x + 1, y - 1, z - 1))).getBlock() == Blocks.OBSIDIAN || (world.getBlockState(BlockPos.containing(x + 1, y - 1, z - 1))).getBlock() == Blocks.BEDROCK)) {
			world.destroyBlock(BlockPos.containing(x + 1, y - 1, z - 1), false);
		}
	}
}