package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.StarfishEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.entity.MobVariantData;
import com.zing.zingsbiomes.client.model.Modelstarfish;

public class StarfishRenderer extends MobRenderer<StarfishEntity, MobVariantRenderState, Modelstarfish> {
	public StarfishRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelstarfish(context.bakeLayer(Modelstarfish.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public MobVariantRenderState createRenderState() {
		return new MobVariantRenderState();
	}

	@Override
	public void extractRenderState(StarfishEntity entity, MobVariantRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.variantIndex = MobVariantData.get(entity);
	}

	@Override
	public Identifier getTextureLocation(MobVariantRenderState state) {
		return MobVariantCatalog.texture(StarfishEntity.class, state.variantIndex, state.isBaby);
	}
}