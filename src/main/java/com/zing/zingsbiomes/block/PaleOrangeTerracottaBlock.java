package com.zing.zingsbiomes.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class PaleOrangeTerracottaBlock extends Block {
	public PaleOrangeTerracottaBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(1.25f, 4.2f).requiresCorrectToolForDrops());
	}
}