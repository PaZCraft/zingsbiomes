package com.zing.zingsbiomes.ai;

import java.util.Comparator;
import java.util.EnumSet;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.phys.AABB;

import com.zing.zingsbiomes.entity.ButterflyEntity;

public class PollinatorAttractionGoal extends Goal {
	private final Mob mob;
	private final double speed;
	private Animal pollinator;

	public PollinatorAttractionGoal(Mob mob, double speed) {
		this.mob = mob;
		this.speed = speed;
		this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
	}

	@Override
	public boolean canUse() {
		if (!this.mob.isAlive() || this.mob instanceof Animal animal && animal.isBaby() || this.mob.getTarget() != null)
			return false;
		AABB searchArea = this.mob.getBoundingBox().inflate(12.0D);
		this.pollinator = this.mob.level().getEntitiesOfClass(Animal.class, searchArea,
				animal -> animal != this.mob && animal.isAlive() && (animal instanceof Bee || animal instanceof ButterflyEntity))
				.stream().min(Comparator.comparingDouble(this.mob::distanceToSqr)).orElse(null);
		return this.pollinator != null && this.mob.distanceToSqr(this.pollinator) > 9.0D;
	}

	@Override
	public boolean canContinueToUse() {
		return this.pollinator != null && this.pollinator.isAlive() && this.mob.getTarget() == null
				&& this.mob.distanceToSqr(this.pollinator) > 9.0D && this.mob.distanceToSqr(this.pollinator) < 144.0D;
	}

	@Override
	public void start() {
		this.moveToPollinator();
	}

	@Override
	public void tick() {
		this.mob.getLookControl().setLookAt(this.pollinator, 10.0F, this.mob.getMaxHeadXRot());
		if (this.mob.getNavigation().isDone() || this.mob.tickCount % 10 == 0)
			this.moveToPollinator();
	}

	@Override
	public void stop() {
		this.mob.getNavigation().stop();
		this.pollinator = null;
	}

	private void moveToPollinator() {
		this.mob.getNavigation().moveTo(this.pollinator, this.speed);
	}
}
