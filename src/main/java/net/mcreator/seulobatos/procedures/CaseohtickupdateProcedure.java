package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

public class CaseohtickupdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (!(world.getBlockState(BlockPos.containing(x, y - 1, z))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x, y - 1, z), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x + 1, y - 1, z))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x + 1, y - 1, z), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x - 1, y - 1, z), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x, y - 1, z - 1))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x, y - 1, z - 1), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x, y - 1, z + 1))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x, y - 1, z + 1), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x + 1, y - 1, z + 1))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x + 1, y - 1, z + 1), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x - 1, y - 1, z + 1))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x - 1, y - 1, z + 1), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x - 1, y - 1, z - 1))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x - 1, y - 1, z - 1), false);
		}
		if (!(world.getBlockState(BlockPos.containing(x + 1, y - 1, z - 1))).is(BlockTags.create(ResourceLocation.parse("lobatos:immune_caseoh")))) {
			world.destroyBlock(BlockPos.containing(x + 1, y - 1, z - 1), false);
		}
	}
}