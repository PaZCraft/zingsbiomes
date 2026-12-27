package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.SilkwormLarvaEntity;
import com.zing.zingsbiomes.client.model.ModelLepidopteranLarva;

public class SilkwormLarvaRenderer extends MobRenderer<SilkwormLarvaEntity, LivingEntityRenderState, ModelLepidopteranLarva> {
	private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("zingsbiomes", "textures/entity/moth/silkworm.png");

	public SilkwormLarvaRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelLepidopteranLarva(context.bakeLayer(ModelLepidopteranLarva.LAYER_LOCATION)), 0.1F);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return TEXTURE;
	}
}
