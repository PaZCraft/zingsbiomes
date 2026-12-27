package com.zing.zingsbiomes.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import com.zing.zingsbiomes.init.ZingsBiomesModBlocks;

public class SilkwormLarvaEntity extends LepidopteranLarvaEntity {
	public SilkwormLarvaEntity(EntityType<SilkwormLarvaEntity> type, Level level) {
		super(type, level);
	}

	@Override
	protected Block getMatureBlock() {
		return ZingsBiomesModBlocks.MOTH_BALL.get();
	}
}
