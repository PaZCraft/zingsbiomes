package com.zing.zingsbiomes.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

public class SculkTNTPrimedOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;

		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.warden.sonic_charge")), SoundSource.BLOCKS, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.warden.sonic_charge")), SoundSource.BLOCKS, 1, 1, false);
			}
		}

		if (world instanceof ServerLevel serverLevel) {
			AABB bounds = new AABB(x - 15, y - 20, z - 15, x + 15, y + 20, z + 15);
			for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, bounds)) {
				if (target == entity)
					continue;
				double dx = target.getX() - x;
				double dy = target.getEyeY() - (y + 0.5);
				double dz = target.getZ() - z;
				double horizontalDistanceSqr = dx * dx + dz * dz;
				if (horizontalDistanceSqr > 225 || Math.abs(dy) > 20)
					continue;

				if (target.hurtServer(serverLevel, serverLevel.damageSources().sonicBoom(entity), 10.0F)) {
					double horizontalDistance = Math.sqrt(horizontalDistanceSqr);
					if (horizontalDistance > 0.0)
						target.push(dx / horizontalDistance * 2.5, 0.5, dz / horizontalDistance * 2.5);
					else
						target.push(0.0, 0.5, 0.0);
					serverLevel.sendParticles(ParticleTypes.SONIC_BOOM, x, y + 0.5, z, 1, dx, dy, dz, 0.0);
				}
			}
		}
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.warden.sonic_boom")), SoundSource.BLOCKS, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.warden.sonic_boom")), SoundSource.BLOCKS, 1, 1, false);
			}
		}
		world.addParticle(ParticleTypes.SONIC_BOOM, x, y, z, 0, 1, 0);
		if (!entity.level().isClientSide())
			entity.discard();
	}
}