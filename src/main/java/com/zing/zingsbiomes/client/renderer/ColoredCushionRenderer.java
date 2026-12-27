package com.zing.zingsbiomes.client.renderer;

import net.minecraft.client.renderer.entity.CushionRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CushionRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.decoration.Cushion;

import com.zing.zingsbiomes.ZiNGsBiomes;
import com.zing.zingsbiomes.entity.ColoredCushionEntity;

public class ColoredCushionRenderer extends CushionRenderer {
	public ColoredCushionRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	public void extractRenderState(Cushion cushion, CushionRenderState state, float partialTicks) {
		super.extractRenderState(cushion, state, partialTicks);
		if (cushion instanceof ColoredCushionEntity coloredCushion) {
			state.texture = Identifier.fromNamespaceAndPath(ZiNGsBiomes.MODID, "textures/entity/cushion/" + coloredCushion.getCustomColor().getName() + "_cushion.png");
		}
	}
}
