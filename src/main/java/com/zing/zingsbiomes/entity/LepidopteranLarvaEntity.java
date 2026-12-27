package com.zing.zingsbiomes.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public abstract class LepidopteranLarvaEntity extends Animal {
	protected LepidopteranLarvaEntity(EntityType<? extends LepidopteranLarvaEntity> type, Level level) {
		super(type, level);
		setPersistenceRequired();
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 0.2));
		goalSelector.addGoal(2, new RandomLookAroundGoal(this));
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
		return null;
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return false;
	}

	@Override
	public void tick() {
		super.tick();
		if (!level().isClientSide() && getAge() >= 0) {
			BlockPos pos = blockPosition();
			if (level().getBlockState(pos).canBeReplaced()
					&& level().getFluidState(pos).isEmpty()
					&& level().setBlock(pos, getMatureBlock().defaultBlockState(), Block.UPDATE_ALL)) {
				discard();
			}
		}
	}

	protected abstract Block getMatureBlock();

	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes()
				.add(Attributes.MOVEMENT_SPEED, 0.1)
				.add(Attributes.MAX_HEALTH, 2)
				.add(Attributes.FOLLOW_RANGE, 8);
	}
}
