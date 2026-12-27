package com.zing.zingsbiomes.client.renderer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.layers.BlockDecorationLayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.state.BlockState;

import com.zing.zingsbiomes.client.model.Modelwooden_birdzing_baby;
import com.zing.zingsbiomes.client.model.WoodenBirdzingModel;
import com.zing.zingsbiomes.entity.MobVariantData;

public abstract class WoodenBirdzingRenderer<E extends Mob, M extends EntityModel<WoodenBirdzingRenderState> & WoodenBirdzingModel>
		extends BabyMobRenderer<E, WoodenBirdzingRenderState, EntityModel<WoodenBirdzingRenderState>> {
	private static final BlockDisplayContext BLOCK_DISPLAY_CONTEXT = BlockDisplayContext.create();

	private final BlockModelResolver blockModelResolver;
	private final BlockState saplingState;

	protected WoodenBirdzingRenderer(EntityRendererProvider.Context context, M model, Modelwooden_birdzing_baby babyModel, BlockState saplingState) {
		super(context, model, babyModel, 0.5f);
		this.blockModelResolver = context.getBlockModelResolver();
		this.saplingState = saplingState;
		this.addLayer(new BlockDecorationLayer<>(this, state -> state.saplingModel,
				poseStack -> ((WoodenBirdzingModel) this.model).saplingPart().translateAndRotate(poseStack)));
	}

	@Override
	public WoodenBirdzingRenderState createRenderState() {
		return new WoodenBirdzingRenderState();
	}

	@Override
	public void extractRenderState(E entity, WoodenBirdzingRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.variantIndex = MobVariantData.get(entity);
		state.variantClass = entity.getClass();
		this.blockModelResolver.update(state.saplingModel, this.saplingState, BLOCK_DISPLAY_CONTEXT);
	}
}
