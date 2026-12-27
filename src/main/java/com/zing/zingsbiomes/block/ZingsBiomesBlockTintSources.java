package com.zing.zingsbiomes.block;

import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.renderer.block.BlockAndTintGetter;

import com.zing.zingsbiomes.init.ZingsBiomesModBlocks;

import java.util.List;

public final class ZingsBiomesBlockTintSources {
	public static final BlockTintSource ICE_TINT = BlockTintSources.constant(3694022);
	public static final BlockTintSource CACTUS_TINT = mapColorTint();
	public static final BlockTintSource SAND_TINT = mapColorTint();
	public static final BlockTintSource SNOW_TINT = mapColorTint();
	public static final BlockTintSource NETHER_FOLIAGE = BlockTintSources.foliage();
	public static final BlockTintSource END_FOLIAGE = BlockTintSources.foliage();
	public static final BlockTintSource FIRE_TINT = mapColorTint();
	public static final BlockTintSource SIFT_FOLIAGE = BlockTintSources.foliage();
	public static final BlockTintSource GRASS_TINT = BlockTintSources.grass();

	private ZingsBiomesBlockTintSources() {
	}

	public static void registerVanillaBlocks(RegisterColorHandlersEvent.BlockTintSources event) {
		event.getBlockColors().register(List.of(ICE_TINT), Blocks.ICE, Blocks.FROSTED_ICE, Blocks.PACKED_ICE);
		event.getBlockColors().register(List.of(CACTUS_TINT), Blocks.CACTUS, Blocks.CACTUS_FLOWER);
		event.getBlockColors().register(List.of(SAND_TINT), Blocks.SAND, Blocks.SANDSTONE, Blocks.SUSPICIOUS_SAND, Blocks.CHISELED_SANDSTONE, Blocks.CUT_SANDSTONE);
		event.getBlockColors().register(List.of(SNOW_TINT), Blocks.SNOW, Blocks.SNOW_BLOCK, Blocks.POWDER_SNOW);
		event.getBlockColors().register(List.of(NETHER_FOLIAGE), Blocks.CRIMSON_ROOTS, Blocks.WARPED_ROOTS, Blocks.NETHER_SPROUTS);
		event.getBlockColors().register(List.of(END_FOLIAGE), Blocks.CHORUS_PLANT, Blocks.CHORUS_FLOWER);
		event.getBlockColors().register(List.of(FIRE_TINT), Blocks.FIRE, Blocks.CAMPFIRE, Blocks.TORCH, Blocks.WALL_TORCH, Blocks.LANTERN, Blocks.LAVA);
		event.getBlockColors().register(List.of(SAND_TINT, GRASS_TINT), ZingsBiomesModBlocks.GRASSY_SAND.get());
		event.getBlockColors().register(List.of(GRASS_TINT), Blocks.POPPY, Blocks.DANDELION, Blocks.LILAC, Blocks.RED_TULIP, Blocks.ORANGE_TULIP,
				Blocks.WHITE_TULIP, Blocks.PINK_TULIP, Blocks.SPORE_BLOSSOM, Blocks.MOSSY_COBBLESTONE, Blocks.MOSSY_STONE_BRICKS, Blocks.ROSE_BUSH,
				Blocks.PEONY, Blocks.SUNFLOWER, Blocks.BLUE_ORCHID, Blocks.OXEYE_DAISY, Blocks.CAVE_VINES, Blocks.CAVE_VINES_PLANT, Blocks.BEETROOTS,
				Blocks.OAK_SAPLING, Blocks.SPRUCE_SAPLING, Blocks.BIRCH_SAPLING, Blocks.JUNGLE_SAPLING, Blocks.ACACIA_SAPLING, Blocks.DARK_OAK_SAPLING,
				Blocks.SWEET_BERRY_BUSH, Blocks.MOSS_BLOCK, Blocks.MOSS_CARPET, Blocks.SMALL_DRIPLEAF, Blocks.BIG_DRIPLEAF, Blocks.BIG_DRIPLEAF_STEM,
				Blocks.KELP, Blocks.KELP_PLANT, Blocks.SEAGRASS, Blocks.TALL_SEAGRASS);
	}

	private static BlockTintSource mapColorTint() {
		return new BlockTintSource() {
			@Override
			public int color(BlockState state) {
				return state.getMapColor(null, BlockPos.ZERO).col;
			}

			@Override
			public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
				return state.getMapColor(level, pos).col;
			}
		};
	}
}
