package com.zing.zingsbiomes.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.GeyserParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class SulfurTNTPrimedEntity extends PrimedTnt {
	private static final ResourceKey<DamageType> SULFUR_TNT_DAMAGE = ResourceKey.create(
			Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath("zings_biomes", "sulfur_tnt_explosion"));

	public SulfurTNTPrimedEntity(EntityType<? extends SulfurTNTPrimedEntity> type, Level level) {
		super(type, level);
	}

	@Override
	protected void explode() {
		if (!(level() instanceof ServerLevel serverLevel) || !serverLevel.getGameRules().get(GameRules.TNT_EXPLODES))
			return;

		double x = getX();
		double y = getY(0.0625);
		double z = getZ();
		serverLevel.playSound(null, BlockPos.containing(x, y, z), SoundEvents.GEYSER_ERUPTION_START, SoundSource.BLOCKS, 1.0F, 1.0F);
		serverLevel.playSound(null, BlockPos.containing(x, y, z), SoundEvents.GEYSER_ERUPTION_ACTIVE, SoundSource.BLOCKS, 1.0F, 1.0F);
		serverLevel.sendParticles(new GeyserParticleOptions(ParticleTypes.GEYSER, 4), x, y, z, 1, 0.0, 0.0, 0.0, 0.0);

		AABB plume = new AABB(x - 2.5, y - 0.5, z - 2.5, x + 2.5, y + 12.0, z + 2.5);
		for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, plume)) {
			if (target.hurtServer(serverLevel, serverLevel.damageSources().source(SULFUR_TNT_DAMAGE, this), 8.0F)) {
				target.addDeltaMovement(new Vec3(0.0, 1.6, 0.0));
			}
		}

		serverLevel.sendParticles(new GeyserParticleOptions(ParticleTypes.GEYSER_PLUME, 4), x, y, z, 1, 0.0, 0.0, 0.0, 0.0);
	}
}
