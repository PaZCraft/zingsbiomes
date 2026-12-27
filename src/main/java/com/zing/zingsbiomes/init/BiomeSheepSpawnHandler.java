package com.zing.zingsbiomes.init;

import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.item.DyeColor;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;

@EventBusSubscriber
public class BiomeSheepSpawnHandler {
	private static final int RARE_PINK_CHANCE = 5;
	private static final ResourceKey<Biome> SHAMROCK_GLADE = biomeKey("zings_biomes", "shamrock_glade");
	private static final ResourceKey<Biome> SUNSHINE_WOODS = biomeKey("zings_biomes", "sunshine_woods");
	private static final ResourceKey<Biome> HOARFROST_TIMBER = biomeKey("zings_biomes", "hoarfrost_timber");
	private static final ResourceKey<Biome> DAPPLED_FOREST = biomeKey("minecraft", "dappled_forest");
	private static final ResourceKey<Biome> PALE_GARDEN = biomeKey("minecraft", "pale_garden");

	@SubscribeEvent
	public static void onFinalizeSpawn(FinalizeSpawnEvent event) {
		if (event.getSpawnType() != EntitySpawnReason.NATURAL || !(event.getEntity() instanceof Sheep sheep))
			return;

		Holder<Biome> biome = event.getLevel().getBiome(sheep.blockPosition());
		DyeColor[] colors;
		if (biome.is(SHAMROCK_GLADE))
			colors = new DyeColor[] { DyeColor.GREEN, DyeColor.valueOf("ZINGS_BIOMES_MINT"), DyeColor.LIME };
		else if (biome.is(SUNSHINE_WOODS))
			colors = new DyeColor[] { DyeColor.YELLOW, DyeColor.GREEN, DyeColor.valueOf("ZINGS_BIOMES_NEON_YELLOW") };
		else if (biome.is(HOARFROST_TIMBER))
			colors = new DyeColor[] { DyeColor.valueOf("ZINGS_BIOMES_PALE_LIGHT_BLUE"), DyeColor.LIGHT_BLUE, DyeColor.CYAN, DyeColor.BLUE };
		else if (biome.is(DAPPLED_FOREST))
			colors = new DyeColor[] { DyeColor.RED, DyeColor.valueOf("ZINGS_BIOMES_NEON_ORANGE"), DyeColor.ORANGE, DyeColor.YELLOW };
		else if (biome.is(PALE_GARDEN))
			colors = new DyeColor[] { DyeColor.ORANGE, DyeColor.valueOf("ZINGS_BIOMES_PALE_ORANGE"), DyeColor.LIGHT_GRAY };
		else
			return;

		if (event.getLevel().getRandom().nextInt(100) < RARE_PINK_CHANCE)
			sheep.setColor(DyeColor.PINK);
		else
			sheep.setColor(colors[event.getLevel().getRandom().nextInt(colors.length)]);
	}

	private static ResourceKey<Biome> biomeKey(String namespace, String path) {
		return ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(namespace, path));
	}
}
