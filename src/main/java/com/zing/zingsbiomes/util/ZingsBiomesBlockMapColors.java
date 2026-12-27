package com.zing.zingsbiomes.util;

import net.minecraft.world.level.material.MapColor;

import java.util.Locale;

public final class ZingsBiomesBlockMapColors {
	private ZingsBiomesBlockMapColors() {
	}

	public static MapColor forBlockName(String blockName) {
		String name = blockName.toLowerCase(Locale.ROOT);
		MapColor dyeColor = dyeColor(name);
		if (dyeColor != null && isDyedBlock(name))
			return dyeColor;

		if (name.contains("crimson_nylium"))
			return MapColor.CRIMSON_NYLIUM;
		if (name.contains("crimson_hyphae"))
			return MapColor.CRIMSON_HYPHAE;
		if (name.contains("crimson_stem"))
			return MapColor.CRIMSON_STEM;
		if (name.contains("warped_nylium"))
			return MapColor.WARPED_NYLIUM;
		if (name.contains("warped_hyphae"))
			return MapColor.WARPED_HYPHAE;
		if (name.contains("warped_stem"))
			return MapColor.WARPED_STEM;

		if (containsAny(name, "snow", "powder_snow"))
			return MapColor.SNOW;
		if (containsAny(name, "ice", "frost", "cryofrost"))
			return MapColor.ICE;
		if (containsAny(name, "sand", "sandstone"))
			return MapColor.SAND;
		if (containsAny(name, "clay"))
			return MapColor.CLAY;
		if (containsAny(name, "mud", "dirt", "soil", "peat", "loam"))
			return MapColor.DIRT;
		if (containsAny(name, "water", "ocean", "river"))
			return MapColor.WATER;
		if (containsAny(name, "lava", "fire", "torch", "campfire", "lantern"))
			return MapColor.FIRE;
		if (name.contains("quartz"))
			return MapColor.QUARTZ;
		if (containsAny(name, "obsidian", "bedrock", "tar", "coal"))
			return MapColor.COLOR_BLACK;
		if (name.contains("redstone") || name.contains("ruby") || name.contains("carnelian"))
			return MapColor.COLOR_RED;
		if (name.contains("sulfur"))
			return MapColor.COLOR_YELLOW;
		if (name.contains("amber") || name.contains("citrine"))
			return MapColor.COLOR_ORANGE;
		if (name.contains("amethyst") || name.contains("violet") || name.contains("enderite"))
			return MapColor.COLOR_PURPLE;
		if (containsAny(name, "glowstone", "shroomlight", "honey"))
			return MapColor.COLOR_YELLOW;
		if (name.contains("slime"))
			return MapColor.COLOR_GREEN;
		if (containsAny(name, "blue_apatite", "amazonite", "arctic_pearl", "blue_gold", "cryo", "cryocrystal"))
			return MapColor.COLOR_LIGHT_BLUE;
		if (containsAny(name, "chorus", "purpur"))
			return MapColor.COLOR_PURPLE;
		if (name.contains("end_stone") || name.contains("end_rock"))
			return MapColor.COLOR_YELLOW;
		if (name.contains("diamond"))
			return MapColor.DIAMOND;
		if (name.contains("lapis"))
			return MapColor.LAPIS;
		if (name.contains("emerald"))
			return MapColor.EMERALD;
		if (name.contains("gold"))
			return MapColor.GOLD;
		if (containsAny(name, "ore", "metal", "silver", "tin", "iron", "copper", "steel", "bronze"))
			return MapColor.METAL;
		if (containsAny(name, "nether", "netherrack"))
			return MapColor.NETHER;
		if (containsAny(name, "mossy_cobble", "mossy_stone", "stone", "cobble", "rock", "brick", "gravel", "deepslate", "basalt", "andesite",
				"granite", "tuff", "volcanic"))
			return name.contains("deepslate") ? MapColor.DEEPSLATE : MapColor.STONE;
		if (containsAny(name, "log", "plank", "wood", "hanging_sign", "door", "fence", "trapdoor", "button", "pressure_plate", "sign"))
			return MapColor.WOOD;
		if (containsAny(name, "leaf", "leaves", "flower", "grass", "moss", "plant", "root", "sapling", "vine", "fern", "bush", "blossom",
				"mushroom", "shroom", "fungus", "cactus", "kelp", "seagrass", "reed", "clover", "petal", "berry", "orchid", "shrub", "lichen",
				"tulip", "daisy", "lilac", "peony", "poppy", "dandelion", "sunflower", "allium", "anemone", "bamboo", "cane", "beetroot"))
			return MapColor.PLANT;
		if (containsAny(name, "wool", "carpet"))
			return MapColor.WOOL;
		if (name.contains("glass"))
			return MapColor.COLOR_LIGHT_GRAY;
		if (name.contains("candle"))
			return MapColor.SNOW;
		if (containsAny(name, "egg", "lamp", "light"))
			return MapColor.COLOR_YELLOW;
		if (containsAny(name, "chest", "barrel", "ladder", "scaffolding", "bookshelf"))
			return MapColor.WOOD;

		return MapColor.COLOR_GRAY;
	}

	private static MapColor dyeColor(String name) {
		if (name.startsWith("white_"))
			return MapColor.SNOW;
		if (name.startsWith("light_gray_"))
			return MapColor.COLOR_LIGHT_GRAY;
		if (name.startsWith("gray_"))
			return MapColor.COLOR_GRAY;
		if (name.startsWith("black_"))
			return MapColor.COLOR_BLACK;
		if (name.startsWith("brown_"))
			return MapColor.COLOR_BROWN;
		if (name.startsWith("red_") || name.startsWith("crimson_"))
			return MapColor.COLOR_RED;
		if (name.startsWith("orange_") || name.startsWith("pale_orange_") || name.startsWith("neon_orange_"))
			return MapColor.COLOR_ORANGE;
		if (name.startsWith("yellow_") || name.startsWith("neon_yellow_"))
			return MapColor.COLOR_YELLOW;
		if (name.startsWith("lime_") || name.startsWith("mint_"))
			return MapColor.COLOR_LIGHT_GREEN;
		if (name.startsWith("green_"))
			return MapColor.COLOR_GREEN;
		if (name.startsWith("cyan_"))
			return MapColor.COLOR_CYAN;
		if (name.startsWith("light_blue_") || name.startsWith("pale_light_blue_"))
			return MapColor.COLOR_LIGHT_BLUE;
		if (name.startsWith("blue_"))
			return MapColor.COLOR_BLUE;
		if (name.startsWith("purple_") || name.startsWith("violet_"))
			return MapColor.COLOR_PURPLE;
		if (name.startsWith("magenta_"))
			return MapColor.COLOR_MAGENTA;
		if (name.startsWith("pink_"))
			return MapColor.COLOR_PINK;
		return null;
	}

	private static boolean isDyedBlock(String name) {
		return containsAny(name, "wool", "carpet", "concrete", "terracotta", "stained_glass", "shulker", "candle", "banner", "bed", "bundle",
				"harness", "collar", "dye", "glass_pane");
	}

	private static boolean containsAny(String name, String... fragments) {
		for (String fragment : fragments) {
			if (name.contains(fragment))
				return true;
		}
		return false;
	}
}
