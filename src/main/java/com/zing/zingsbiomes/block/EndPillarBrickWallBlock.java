package com.zing.zingsbiomes.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;

public class EndPillarBrickWallBlock extends WallBlock {
	public EndPillarBrickWallBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(3f, 9f).requiresCorrectToolForDrops().noOcclusion().isRedstoneConductor((bs, br, bp) -> false).forceSolidOn());
	}
}