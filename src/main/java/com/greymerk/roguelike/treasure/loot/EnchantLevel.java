package com.greymerk.roguelike.treasure.loot;

public record EnchantLevel(Enchant ench, Integer level) {
	
	public static EnchantLevel of(Enchant ench, int level) {
		return new EnchantLevel(ench, level);
	}
	
	public static EnchantLevel of(Enchant ench) {
		return new EnchantLevel(ench, Enchant.getMaxRank(ench));
	}
	
}
