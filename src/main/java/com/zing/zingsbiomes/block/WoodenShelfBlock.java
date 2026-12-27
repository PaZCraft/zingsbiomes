package com.zing.zingsbiomes.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ShelfBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;

import com.zing.zingsbiomes.block.entity.WoodenShelfBlockEntity;

public class WoodenShelfBlock extends ShelfBlock {
	public WoodenShelfBlock(BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
		return new WoodenShelfBlockEntity(blockPos, blockState);
	}
}
