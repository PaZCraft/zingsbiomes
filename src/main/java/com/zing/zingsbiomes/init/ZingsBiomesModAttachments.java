package com.zing.zingsbiomes.init;

import com.mojang.serialization.Codec;
import com.zing.zingsbiomes.ZiNGsBiomes;

import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class ZingsBiomesModAttachments {
	public static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, ZiNGsBiomes.MODID);
	public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> MOB_VARIANT = REGISTRY.register("mob_variant",
			() -> AttachmentType.builder(() -> 0).serialize(Codec.INT).sync(ByteBufCodecs.VAR_INT).build());

	private ZingsBiomesModAttachments() {
	}
}
