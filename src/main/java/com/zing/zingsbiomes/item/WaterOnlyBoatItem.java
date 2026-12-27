package com.zing.zingsbiomes.item;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class WaterOnlyBoatItem extends BoatItem {
	public WaterOnlyBoatItem(EntityType<? extends AbstractBoat> entityType, Item.Properties properties) {
		super(entityType, properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		Vec3 start = player.getEyePosition();
		Vec3 end = start.add(player.getViewVector(1.0F).scale(5.0D));
		BlockHitResult hit = level.clip(new ClipContext(start, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.ANY, player));
		if (hit.getType() != HitResult.Type.BLOCK || !level.getFluidState(hit.getBlockPos()).is(FluidTags.WATER))
			return InteractionResult.PASS;

		return super.use(level, player, hand);
	}
}
