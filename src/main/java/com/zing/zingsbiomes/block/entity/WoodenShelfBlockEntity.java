package com.zing.zingsbiomes.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShelfBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import com.zing.zingsbiomes.init.ZingsBiomesModBlockEntities;

public class WoodenShelfBlockEntity extends ShelfBlockEntity {
	public WoodenShelfBlockEntity(BlockPos blockPos, BlockState blockState) {
		super(blockPos, blockState);
	}

	@Override
	public BlockEntityType<?> getType() {
		return ZingsBiomesModBlockEntities.WOODEN_SHELF.get();
	}
}
