package com.zing.zingsbiomes.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import com.zing.zingsbiomes.block.entity.ColoredShulkerBoxBlockEntity;
import com.zing.zingsbiomes.init.ZingsBiomesModBlockEntities;

public class ColoredShulkerBoxBlock extends ShulkerBoxBlock {
	public ColoredShulkerBoxBlock(DyeColor color, BlockBehaviour.Properties properties) {
		super(color, properties);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
		return new ColoredShulkerBoxBlockEntity(blockPos, blockState);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return createTickerHelper(type, ZingsBiomesModBlockEntities.COLORED_SHULKER_BOX.get(), ShulkerBoxBlockEntity::tick);
	}
}
