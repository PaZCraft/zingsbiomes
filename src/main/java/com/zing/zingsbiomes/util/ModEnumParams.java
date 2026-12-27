package com.zing.zingsbiomes.util;

import net.minecraft.world.level.material.MapColor;

public class ModEnumParams {
	public static Object[] getCrimsonDyeParams() {
		return dyeParams(16, "crimson", 14423100, MapColor.COLOR_RED, MapColor.TERRACOTTA_RED, 14423100, 14423100);
	}

	public static Object[] getVioletDyeParams() {
		return dyeParams(17, "violet", 0x8F00FF, MapColor.COLOR_PURPLE, MapColor.TERRACOTTA_PURPLE, 0x8F00FF, 0x8F00FF);
	}

	public static Object[] getMintDyeParams() {
		return dyeParams(18, "mint", 0x98FF98, MapColor.COLOR_GREEN, MapColor.TERRACOTTA_GREEN, 0x98FF98, 0x98FF98);
	}

	public static Object[] getPaleOrangeDyeParams() {
		return dyeParams(19, "pale_orange", 0xFFCC99, MapColor.COLOR_ORANGE, MapColor.TERRACOTTA_ORANGE, 0xFFCC99, 0xFFCC99);
	}

	public static Object[] getPaleLightBlueDyeParams() {
		return dyeParams(20, "pale_light_blue", 0xADD8E6, MapColor.COLOR_LIGHT_BLUE, MapColor.TERRACOTTA_LIGHT_BLUE, 0xADD8E6, 0xADD8E6);
	}

	public static Object[] getNeonYellowDyeParams() {
		return dyeParams(21, "neon_yellow", 0xFFFF00, MapColor.COLOR_YELLOW, MapColor.TERRACOTTA_YELLOW, 0xFFFF00, 0xFFFF00);
	}

	public static Object[] getNeonOrangeDyeParams() {
		return dyeParams(22, "neon_orange", 0xFF5F00, MapColor.COLOR_ORANGE, MapColor.TERRACOTTA_ORANGE, 0xFF5F00, 0xFF5F00);
	}

	private static Object[] dyeParams(int id, String name, int textureColor, MapColor mapColor, MapColor terracottaColor, int fireworkColor, int textColor) {
		return new Object[] { id, name, textureColor, mapColor, terracottaColor, fireworkColor, textColor };
	}
}
