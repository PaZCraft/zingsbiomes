package com.zing.zingsbiomes.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SlabBlock;

public class EndPillarBrickSlabBlock extends SlabBlock {
	public EndPillarBrickSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(3f, 9f).requiresCorrectToolForDrops());
	}
}