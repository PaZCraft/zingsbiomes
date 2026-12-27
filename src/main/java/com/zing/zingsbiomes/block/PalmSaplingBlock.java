package com.zing.zingsbiomes.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.util.random.WeightedList;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class PalmSaplingBlock extends SaplingBlock {
	public static final TreeGrower TREE_GROWER = new TreeGrower("palm_sapling", WeightedList.of(getFeatureKey("zings_biomes:palm_tree_jungle"), getFeatureKey("zings_biomes:palm_tree_mushroon")), WeightedList.of(getFeatureKey("zings_biomes:palm_tree_jungle")), WeightedList.of(getFeatureKey("zings_biomes:palm_tree_mushroon")), getFeatureKey("zings_biomes:palm_tree_jungle"));

	public PalmSaplingBlock(BlockBehaviour.Properties properties) {
		super(TREE_GROWER, properties.mapColor(MapColor.PLANT).randomTicks().sound(SoundType.GRASS).instabreak().noCollision().pushReaction(PushReaction.POPPED));
	}

	@Override
	public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
		return 100;
	}

	@Override
	public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
		return 60;
	}

	private static ResourceKey<Feature> getFeatureKey(String feature) {
		return ResourceKey.create(Registries.FEATURE, Identifier.parse(feature));
	}
}