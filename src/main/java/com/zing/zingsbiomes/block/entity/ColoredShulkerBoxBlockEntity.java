package com.zing.zingsbiomes.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import com.zing.zingsbiomes.init.ZingsBiomesModBlockEntities;

public class ColoredShulkerBoxBlockEntity extends ShulkerBoxBlockEntity {
	public ColoredShulkerBoxBlockEntity(BlockPos blockPos, BlockState blockState) {
		super(((ShulkerBoxBlock) blockState.getBlock()).getColor(), blockPos, blockState);
	}

	@Override
	public BlockEntityType<?> getType() {
		return ZingsBiomesModBlockEntities.COLORED_SHULKER_BOX.get();
	}
}
