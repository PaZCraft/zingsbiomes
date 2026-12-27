package com.zing.zingsbiomes.init;

import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.entity.MobVariantData;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Mob;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.BabyEntitySpawnEvent;

public final class MobVariantEvents {
	private MobVariantEvents() {
	}

	public static void register() {
		NeoForge.EVENT_BUS.addListener(MobVariantEvents::onEntityJoin);
		NeoForge.EVENT_BUS.addListener(MobVariantEvents::onBabySpawn);
	}

	private static void onEntityJoin(EntityJoinLevelEvent event) {
		if (event.getLevel().isClientSide() || !(event.getEntity() instanceof Mob mob))
			return;
		int count = MobVariantCatalog.variantCount(mob);
		if (count > 1 && !mob.hasData(ZingsBiomesModAttachments.MOB_VARIANT))
			MobVariantData.set(mob, mob.getRandom().nextInt(count));
	}

	private static void onBabySpawn(BabyEntitySpawnEvent event) {
		AgeableMob child = event.getChild();
		int count = MobVariantCatalog.variantCount(child);
		if (count <= 1)
			return;
		Mob parentA = event.getParentA();
		Mob parentB = event.getParentB();
		boolean aMatches = parentA.getClass() == child.getClass();
		boolean bMatches = parentB.getClass() == child.getClass();
		if (!aMatches && !bMatches)
			return;
		Mob parent = aMatches && bMatches && child.getRandom().nextBoolean() ? parentB : aMatches ? parentA : parentB;
		MobVariantData.set(child, MobVariantData.get(parent));
	}
}
