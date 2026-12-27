package com.zing.zingsbiomes.entity;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.ItemTags;

public final class WoodenBirdzingDamage {
	private WoodenBirdzingDamage() {
	}

	public static boolean isAxeMeleeDamage(DamageSource source) {
		Entity attacker = source.getEntity();
		return attacker instanceof LivingEntity livingEntity
				&& source.getDirectEntity() == attacker
				&& livingEntity.getMainHandItem().is(ItemTags.AXES);
	}
}
