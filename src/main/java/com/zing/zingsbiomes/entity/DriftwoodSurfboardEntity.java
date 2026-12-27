package com.zing.zingsbiomes.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.Level;

import com.zing.zingsbiomes.init.ZingsBiomesModItems;

public class DriftwoodSurfboardEntity extends Boat {
	public DriftwoodSurfboardEntity(EntityType<DriftwoodSurfboardEntity> type, Level level) {
		super(type, level, ZingsBiomesModItems.DRIFTWOOD_SURFBOARD_SPAWN_EGG);
	}
}