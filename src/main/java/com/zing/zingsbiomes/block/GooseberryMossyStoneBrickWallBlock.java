package com.zing.zingsbiomes.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;

public class GooseberryMossyStoneBrickWallBlock extends WallBlock {
	public GooseberryMossyStoneBrickWallBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.5f, 6f).requiresCorrectToolForDrops().forceSolidOn());
	}
}