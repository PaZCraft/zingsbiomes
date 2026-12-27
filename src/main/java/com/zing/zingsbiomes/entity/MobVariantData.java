package com.zing.zingsbiomes.entity;

import com.zing.zingsbiomes.init.ZingsBiomesModAttachments;

import net.minecraft.world.entity.Entity;

public final class MobVariantData {
	private MobVariantData() {
	}

	public static int get(Entity entity) {
		int count = MobVariantCatalog.variantCount(entity);
		if (count <= 0 || !entity.hasData(ZingsBiomesModAttachments.MOB_VARIANT))
			return 0;
		return Math.floorMod(entity.getData(ZingsBiomesModAttachments.MOB_VARIANT), count);
	}

	public static void set(Entity entity, int variant) {
		int count = MobVariantCatalog.variantCount(entity);
		if (count <= 0)
			return;
		int normalized = Math.floorMod(variant, count);
		if (entity.hasData(ZingsBiomesModAttachments.MOB_VARIANT) && get(entity) == normalized)
			return;
		entity.setData(ZingsBiomesModAttachments.MOB_VARIANT, normalized);
		entity.syncData(ZingsBiomesModAttachments.MOB_VARIANT);
	}
}
