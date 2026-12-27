package com.zing.zingsbiomes.client.renderer;

import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class WoodenBirdzingRenderState extends LivingEntityRenderState {
	public final BlockModelRenderState saplingModel = new BlockModelRenderState();
	public int variantIndex;
	public Class<?> variantClass;
}
