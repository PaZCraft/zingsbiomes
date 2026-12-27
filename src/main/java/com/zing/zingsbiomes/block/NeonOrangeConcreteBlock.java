package com.zing.zingsbiomes.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class NeonOrangeConcreteBlock extends Block {
	public NeonOrangeConcreteBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.8f, 1.8f).requiresCorrectToolForDrops());
	}
}