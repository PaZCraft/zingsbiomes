package com.zing.zingsbiomes.util;

import net.minecraft.world.level.block.SoundType;

import java.util.Locale;

public final class ZingsBiomesBlockSoundTypes {
	private ZingsBiomesBlockSoundTypes() {
	}

	public static SoundType forBlockName(String blockName) {
		String name = blockName.toLowerCase(Locale.ROOT);
		if (name.contains("spore_blossom"))
			return SoundType.SPORE_BLOSSOM;
		if (name.contains("cactus_flower"))
			return SoundType.CACTUS_FLOWER;
		if (name.contains("campfire"))
			return SoundType.WOOD;
		if (name.contains("torch"))
			return SoundType.WOOD;
		if (name.contains("fire"))
			return SoundType.WOOL;
		if (name.contains("cave_vine"))
			return SoundType.CAVE_VINES;
		if (name.contains("sweet_berry_bush"))
			return SoundType.SWEET_BERRY_BUSH;
		if (name.contains("big_dripleaf"))
			return SoundType.BIG_DRIPLEAF;
		if (name.contains("small_dripleaf"))
			return SoundType.SMALL_DRIPLEAF;
		if (name.contains("moss_carpet"))
			return SoundType.MOSS_CARPET;
		if (name.contains("moss_block"))
			return SoundType.MOSS;
		if (name.contains("lily_pad"))
			return SoundType.LILY_PAD;
		if (name.contains("nether_sprout"))
			return SoundType.NETHER_SPROUTS;
		if (name.contains("nether_root") || name.contains("crimson_root") || name.contains("warped_root"))
			return SoundType.ROOTS;
		if (name.contains("nylium"))
			return SoundType.NYLIUM;
		if (name.contains("wart_block"))
			return SoundType.WART_BLOCK;
		if (name.contains("nether_gold_ore"))
			return SoundType.NETHER_GOLD_ORE;
		if (name.contains("nether_ore"))
			return SoundType.NETHER_ORE;
		if (name.contains("netherite"))
			return SoundType.NETHERITE_BLOCK;
		if (name.contains("nether_brick"))
			return SoundType.NETHER_BRICKS;
		if (name.contains("netherrack"))
			return SoundType.NETHERRACK;

		if (name.contains("copper"))
			return SoundType.COPPER;
		if (name.contains("tuff"))
			return SoundType.TUFF;
		if (name.contains("basalt"))
			return SoundType.BASALT;
		if (name.contains("deepslate"))
			return SoundType.DEEPSLATE;
		if (name.contains("amethyst"))
			return SoundType.AMETHYST;
		if (name.contains("bamboo"))
			return SoundType.BAMBOO;
		if (name.contains("fungus"))
			return SoundType.FUNGUS;
		if (name.contains("water"))
			return SoundType.WET_GRASS;
		if (name.contains("suspicious_sand"))
			return SoundType.SUSPICIOUS_SAND;
		if (name.contains("powder_snow"))
			return SoundType.POWDER_SNOW;
		if (name.contains("snow"))
			return SoundType.SNOW;
		if (containsAny(name, "ice", "frost"))
			return SoundType.GLASS;
		if (containsAny(name, "sand", "sandstone"))
			return SoundType.SAND;
		if (name.contains("mud"))
			return name.contains("brick") ? SoundType.MUD_BRICKS : SoundType.MUD;
		if (containsAny(name, "dirt", "soil", "gravel", "scree", "peat", "loam"))
			return SoundType.GRAVEL;
		if (containsAny(name, "coral", "reefstone", "barnacle", "anemone"))
			return SoundType.CORAL_BLOCK;
		if (name.contains("candle"))
			return SoundType.CANDLE;
		if (name.contains("lantern"))
			return SoundType.LANTERN;
		if (containsAny(name, "glass"))
			return SoundType.GLASS;
		if (containsAny(name, "wool", "carpet"))
			return SoundType.WOOL;
		if (containsAny(name, "concrete", "terracotta", "stone", "cobble", "rock", "brick", "andesite", "granite", "volcanic", "ore"))
			return SoundType.STONE;
		if (containsAny(name, "crimson", "warped", "nether"))
			return SoundType.NETHER_WOOD;
		if (containsAny(name, "metal", "silver", "tin", "iron", "steel", "bronze", "gold", "chain"))
			return SoundType.METAL;
		if (containsAny(name, "crystal", "pearl"))
			return SoundType.AMETHYST;
		if (containsAny(name, "glowstone", "shroomlight"))
			return SoundType.SHROOMLIGHT;
		if (name.contains("honey"))
			return SoundType.HONEY_BLOCK;
		if (name.contains("slime"))
			return SoundType.SLIME_BLOCK;
		if (containsAny(name, "log", "plank", "wood", "hanging_sign", "door", "fence", "trapdoor", "button", "pressure_plate", "sign", "chest",
				"barrel", "ladder", "scaffolding", "bookshelf"))
			return SoundType.WOOD;
		if (containsAny(name, "crop", "beetroot", "carrot", "potato", "wheat"))
			return SoundType.CROP;
		if (containsAny(name, "flower", "grass", "leaf", "leaves", "moss", "plant", "root", "sapling", "vine", "fern", "bush", "blossom",
				"mushroom", "shroom", "fungus", "cactus", "kelp", "seagrass", "reed", "clover", "petal", "berry", "orchid", "shrub", "lichen",
				"tulip", "daisy", "lilac", "peony", "poppy", "dandelion", "sunflower", "allium", "bamboo", "cane"))
			return SoundType.GRASS;

		return SoundType.STONE;
	}

	private static boolean containsAny(String name, String... fragments) {
		for (String fragment : fragments) {
			if (name.contains(fragment))
				return true;
		}
		return false;
	}
}
