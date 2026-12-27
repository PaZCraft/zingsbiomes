package com.zing.zingsbiomes.block;

import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import com.zing.zingsbiomes.init.ZingsBiomesModBlocks;

import java.util.List;

public class BlockOfCyrofrostBlock extends Block {
	public BlockOfCyrofrostBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.AMETHYST).strength(1f, 10f));
	}

	public static void blockColorLoad(RegisterColorHandlersEvent.BlockTintSources event) {
		event.getBlockColors().register(List.of(ZingsBiomesBlockTintSources.ICE_TINT), ZingsBiomesModBlocks.BLOCK_OF_ICE_CRYSTAL.get());
	}
}