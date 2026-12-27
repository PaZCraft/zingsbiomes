package com.zing.zingsbiomes.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PostSpawnProcessor;
import net.minecraft.world.entity.decoration.Cushion;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

import com.zing.zingsbiomes.entity.ColoredCushionEntity;
import com.zing.zingsbiomes.init.ZingsBiomesModEntities;

public class ColoredCushionItem extends Item {
	private final CustomCushionColor color;

	public ColoredCushionItem(Item.Properties properties, CustomCushionColor color) {
		super(properties);
		this.color = color;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		context = recalculateContextForSpecialCollisionShapes(context);
		if (context.getClickedFace() != Direction.UP) {
			return InteractionResult.FAIL;
		}

		BlockPlaceContext placeContext = new BlockPlaceContext(context);
		BlockPos blockPos = placeContext.getClickedPos();
		Vec3 entityPos = Vec3.atCenterOfWithY(blockPos, context.getClickLocation().y);
		EntityType<Cushion> entityType = ZingsBiomesModEntities.CUSTOM_CUSHION.get();
		AABB spawnBox = entityType.getSpawnAABB(entityPos);
		Level level = context.getLevel();
		if (!Cushion.canBePlacedAt(level, spawnBox)) {
			return InteractionResult.FAIL;
		}

		if (level instanceof ServerLevel serverLevel) {
			if (!serverLevel.getEntitiesOfClass(Cushion.class, spawnBox).isEmpty()) {
				return InteractionResult.FAIL;
			}

			ItemStack itemStack = context.getItemInHand();
			PostSpawnProcessor postSpawnProcessor = EntityType.createDefaultStackConfig(level, itemStack, placeContext.getPlayer());
			Cushion spawnedEntity = entityType.create(serverLevel, postSpawnProcessor, blockPos, EntitySpawnReason.SPAWN_ITEM_USE, true, true);
			if (spawnedEntity == null) {
				return InteractionResult.FAIL;
			}
			if (!(spawnedEntity instanceof ColoredCushionEntity cushion)) {
				throw new IllegalStateException("Custom cushion entity type created " + spawnedEntity.getClass().getName());
			}
			cushion.setCustomColor(this.color);
			cushion.snapTo(entityPos, Direction.fromYRot(placeContext.getRotation()).toYRot(), 0.0F);
			serverLevel.addFreshEntity(cushion);
			cushion.destroyIfInFire(serverLevel);
			level.playSound(null, cushion.getX(), cushion.getY(), cushion.getZ(), SoundEvents.CUSHION_PLACE, SoundSource.BLOCKS, 0.75F, 0.8F);
			cushion.gameEvent(GameEvent.ENTITY_PLACE, context.getPlayer());
			itemStack.consume(1, placeContext.getPlayer());
		}

		return InteractionResult.SUCCESS;
	}

	private static UseOnContext recalculateContextForSpecialCollisionShapes(UseOnContext context) {
		Player player = context.getPlayer();
		if (player == null) {
			return context;
		}

		Level level = context.getLevel();
		BlockPos blockPos = context.getClickedPos();
		BlockState blockState = level.getBlockState(blockPos);
		if (!blockState.is(BlockTags.CUSHION_USES_COLLISION_SHAPE)) {
			return context;
		}

		Vec3 eyePosition = player.getEyePosition();
		Vec3 clickLocation = context.getClickLocation();
		Vec3 pointBeyondClick = clickLocation.add(clickLocation.subtract(eyePosition).normalize().scale(0.001));
		VoxelShape collisionShape = blockState.getCollisionShape(level, blockPos);
		BlockHitResult hitResult = collisionShape.clip(eyePosition, pointBeyondClick, blockPos);
		return hitResult == null ? context : new UseOnContext(player, context.getHand(), hitResult);
	}
}
