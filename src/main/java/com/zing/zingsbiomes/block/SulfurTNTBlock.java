package com.zing.zingsbiomes.block;

import com.zing.zingsbiomes.entity.SulfurTNTPrimedEntity;
import com.zing.zingsbiomes.init.ZingsBiomesModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.GameType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;

public class SulfurTNTBlock extends TntBlock {
	public SulfurTNTBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.SAND).strength(0.0F));
	}

	@Override
	public boolean onCaughtFire(BlockState state, Level level, BlockPos pos, Direction face, LivingEntity igniter, ItemStack ignitionItem) {
		if (!(level instanceof ServerLevel serverLevel) || !serverLevel.getGameRules().get(GameRules.TNT_EXPLODES))
			return false;
		if (igniter instanceof Player player && player.gameMode() == GameType.ADVENTURE
				&& !ignitionItem.canBreakBlockInAdventureMode(new BlockInWorld(level, pos, false)))
			return false;

		level.removeBlock(pos, false);
		SulfurTNTPrimedEntity primed = createPrimedTnt(serverLevel, pos, state);
		serverLevel.addFreshEntity(primed);
		level.playSound(null, primed, SoundEvents.TNT_PRIMED, SoundSource.BLOCKS, 1.0F, 1.0F);
		level.gameEvent(igniter, GameEvent.PRIME_FUSE, pos);
		return true;
	}

	@Override
	public void wasExploded(ServerLevel level, BlockPos pos, Explosion explosion) {
		if (level.getGameRules().get(GameRules.TNT_EXPLODES)) {
			SulfurTNTPrimedEntity primed = createPrimedTnt(level, pos, defaultBlockState());
			primed.setFuse(SulfurTNTPrimedEntity.getRandomShortFuse(primed.getFuse(), level.getRandom()));
			level.addFreshEntity(primed);
		}
	}

	private SulfurTNTPrimedEntity createPrimedTnt(ServerLevel level, BlockPos pos, BlockState state) {
		SulfurTNTPrimedEntity primed = new SulfurTNTPrimedEntity(ZingsBiomesModEntities.SULFUR_TNT_PRIMED.get(), level);
		primed.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
		double angle = level.getRandom().nextDouble() * Math.PI * 2.0;
		primed.setDeltaMovement(-Math.sin(angle) * 0.02, 0.2, -Math.cos(angle) * 0.02);
		primed.setFuse(SulfurTNTPrimedEntity.DEFAULT_FUSE_TIME);
		primed.setBlockState(state);
		return primed;
	}
}
