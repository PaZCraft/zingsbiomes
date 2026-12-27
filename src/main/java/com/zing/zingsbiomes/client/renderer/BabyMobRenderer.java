package com.zing.zingsbiomes.client.renderer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Mob;

public abstract class BabyMobRenderer<T extends Mob, S extends LivingEntityRenderState, M extends EntityModel<? super S>>
		extends AgeableMobRenderer<T, S, M> {
	protected BabyMobRenderer(EntityRendererProvider.Context context, M adultModel, M babyModel, float shadowRadius) {
		super(context, adultModel, babyModel, shadowRadius);
	}
}
