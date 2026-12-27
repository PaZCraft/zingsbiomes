package com.zing.zingsbiomes.entity;

import java.util.List;
import java.util.Map;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

public final class MobVariantCatalog {
	private static final Map<Class<?>, VariantSet> VARIANTS = Map.ofEntries(
			Map.entry(AzaleaWoodenBirdzingEntity.class, birdzings("azalea", "mangrove")),
			Map.entry(BaldWoodenBirdzingEntity.class, birdzings("driftwood_blue", "driftwood_red", "driftwood_yellow", "poplar_orange", "poplar_red", "poplar_yellow")),
			Map.entry(BambooWoodenBirdzingEntity.class, birdzings("bamboo")),
			Map.entry(ButterflyEntity.class, variants("entity/butterfly",
					"butterfly_dead_leaf", "butterfly_decaying", "butterfly_disruptive", "butterfly_eyespot", "butterfly_glasswing_amber", "butterfly_glasswing_black",
					"butterfly_glasswing_pink", "butterfly_glasswing_white", "butterfly_granite", "butterfly_monarch_cream", "butterfly_monarch_orange",
					"butterfly_moss", "butterfly_shimmering_blue", "butterfly_shimmering_gold", "butterfly_shimmering_green", "butterfly_shimmering_purple",
					"butterfly_shimmering_rainbow", "butterfly_shimmering_silver")),
			Map.entry(CherryWoodenBirdzingEntity.class, birdzings("blackberry", "blueberry", "cherry", "cranberry", "glow_berry", "goldenberry", "gooseberry",
					"raspberry", "redberry", "strawberry", "sweet_berry")),
			Map.entry(ChorusSnailEntity.class, variants("entity/chorus_snail", "chorus_snail_blue", "chorus_snail_green", "chorus_snail_purple", "chorus_snail_yellow")),
			Map.entry(CrimsonWoodenBirdzingEntity.class, birdzings("crimson", "warped", "wither", "yolked")),
			Map.entry(DragonflyEntity.class, variants("entity/dragonfly", "dragonfly_blue", "dragonfly_bronze", "dragonfly_copper", "dragonfly_gold", "dragonfly_green",
					"dragonfly_pink", "dragonfly_purple", "dragonfly_red", "dragonfly_yellow")),
			Map.entry(EndWoodenBirdzingEntity.class, birdzings("chorus", "end_spruce")),
			Map.entry(JellyfishEntity.class, variants("entity/jellyfish", "jellyfish_blue", "jellyfish_pink", "jellyfish_purple", "jellyfish_teal", "jellyfish_yellow")),
			Map.entry(KoiEntity.class, variants("entity/koi", "koi_asagi", "koi_bekko", "koi_kohaku", "koi_ogon", "koi_showa", "koi_shusui", "koi_taisho_sanke", "koi_utsurimono")),
			Map.entry(LadybugEntity.class, variants("entity/ladybug", "ladybug_blue", "ladybug_brown", "ladybug_gray", "ladybug_orange", "ladybug_pink", "ladybug_red",
					"ladybug_yellow")),
			Map.entry(LemurEntity.class, variants("entity/lemur", "lemur_black", "lemur_blue_eye_black", "lemur_julian", "lemur_red_belly", "lemur_ring_tailed", "lemur_white_head")),
			Map.entry(OakWoodenBirdzingEntity.class, birdzings("acacia", "baobab", "birch", "blackwood", "dark_oak", "fir", "frozegrove", "grazed_spruce_blue",
					"grazed_spruce_brown", "grazed_spruce_green", "heartwood", "hoarfrost", "jungle", "mossbark", "oak", "palm", "shamrock_willow", "spruce", "willow",
					"sunshine_green", "sunshine_yellow")),
			Map.entry(PaleWoodenBirdzingEntity.class, birdzings("pale_oak", "ultraviolet_oak")),
			Map.entry(SeahorseEntity.class, variants("entity/seahorse", "seahorse_black", "seahorse_blue", "seahorse_brown", "seahorse_green", "seahorse_grey",
					"seahorse_orange", "seahorse_purple", "seahorse_red", "seahorse_white", "seahorse_yellow")),
			Map.entry(SpringtailEntity.class, variants("entity/springtail", "springtail_aqua", "springtail_blue", "springtail_green", "springtail_lavender", "springtail_lime",
					"springtail_orange", "springtail_pink", "springtail_purple", "springtail_red", "springtail_teal", "springtail_yellow")),
			Map.entry(StarfishEntity.class, variants("entity/starfish", "starfish_blue", "starfish_orange", "starfish_pink", "starfish_purple", "starfish_red")),
			Map.entry(WaterBuffaloEntity.class, variants("entity/water_buffalo", "water_buffalo_albino", "water_buffalo_black")));

	private MobVariantCatalog() {
	}

	public static int variantCount(Entity entity) {
		VariantSet set = VARIANTS.get(entity.getClass());
		return set == null ? 0 : set.variants().size();
	}

	public static Identifier texture(Class<?> entityClass, int index, boolean baby) {
		VariantSet set = VARIANTS.get(entityClass);
		if (set == null || set.variants().isEmpty())
			throw new IllegalArgumentException("No texture variants registered for " + entityClass.getName());
		VariantTexture variant = set.variants().get(Math.floorMod(index, set.variants().size()));
		String path = baby && variant.babyPath() != null ? variant.babyPath() : variant.adultPath();
		return Identifier.fromNamespaceAndPath("zingsbiomes", "textures/" + path);
	}

	private static VariantSet variants(String directory, String... names) {
		return new VariantSet(List.of(names).stream().map(name -> new VariantTexture(directory + "/" + name + ".png", null)).toList());
	}

	private static VariantSet birdzings(String... names) {
		return new VariantSet(List.of(names).stream().map(name -> {
			String adultName = name.startsWith("sunshine_") || name.equals("end_spruce") ? (name.equals("end_spruce") ? "chorus" : "sunshine") : name;
			String babyName = name.equals("sunshine_green") || name.equals("sunshine_yellow") ? name + "_baby" : name + "_baby";
			String adultPath = "entity/birdzing/wooden_birdzing_" + adultName + ".png";
			String babyPath = "entity/birdzing/wooden_birdzing_" + babyName + ".png";
			return new VariantTexture(adultPath, babyPath);
		}).toList());
	}

	private record VariantSet(List<VariantTexture> variants) {
	}

	private record VariantTexture(String adultPath, String babyPath) {
	}
}
