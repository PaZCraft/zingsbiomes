package com.zing.zingsbiomes.item;

public enum CustomCushionColor {
	CRIMSON("crimson"),
	VIOLET("violet"),
	MINT("mint"),
	PALE_ORANGE("pale_orange"),
	PALE_LIGHT_BLUE("pale_light_blue"),
	NEON_YELLOW("neon_yellow"),
	NEON_ORANGE("neon_orange");

	private final String name;

	CustomCushionColor(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public static CustomCushionColor fromName(String name) {
		for (CustomCushionColor color : values()) {
			if (color.name.equals(name)) {
				return color;
			}
		}
		throw new IllegalArgumentException("Unknown cushion color: " + name);
	}
}
