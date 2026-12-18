package com.greymerk.roguelike.treasure.loot.provider;

import java.util.List;

import com.greymerk.roguelike.config.Config;
import com.greymerk.roguelike.dungeon.Difficulty;
import com.greymerk.roguelike.treasure.loot.Enchant;
import com.greymerk.roguelike.treasure.loot.EnchantLevel;
import com.greymerk.roguelike.treasure.loot.Equipment;
import com.greymerk.roguelike.treasure.loot.Loot;
import com.greymerk.roguelike.treasure.loot.Quality;
import com.greymerk.roguelike.util.TextFormat;
import net.minecraft.core.RegistryAccess;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;

public class ItemSpecialty extends ItemBase {
	
	private Equipment type;
	private Quality quality;
	
	private RegistryAccess reg;
	
	public ItemSpecialty(RegistryAccess reg, int weight, Difficulty diff){
		super(weight, diff);
		this.reg = reg;
	}
	
	public ItemSpecialty(RegistryAccess reg, int weight, Difficulty diff, Equipment type, Quality q){
		super(weight, diff);
		this.type = type;
		this.quality = q;
		this.reg = reg;
	}
	
	public ItemSpecialty(RegistryAccess reg, int weight, Difficulty diff, Quality q){
		super(weight, diff);
		this.quality = q;
		this.reg = reg;
	}
	
	@Override
	public ItemStack get(RandomSource rand){
		Equipment t = this.type == null ? Equipment.values()[rand.nextInt(Equipment.values().length)] : this.type;
		Quality q = this.quality == null ? Quality.get(rand, diff, t) : this.quality;
		return getRandomItem(reg, t, rand, q);
	}
		
	public static ItemStack getRandomItem(RegistryAccess reg, RandomSource rand, Difficulty diff){
		return getRandomItem(reg, Equipment.values()[rand.nextInt(Equipment.values().length)], rand, diff);
	}
	
	
	public static ItemStack getRandomItem(RegistryAccess reg, Equipment type, RandomSource rand, Difficulty diff){
		return getRandomItem(reg, type, rand, Quality.get(rand, diff, type));
	}
	
	public static ItemStack getRandomItem(RegistryAccess reg, Equipment type, RandomSource rand, Quality quality){
		
		ItemStack item;
		
		switch(type){
		case SWORD: item = getSword(reg, rand, quality); break;
		case BOW: item = getBow(reg, rand, quality); break;
		case HELMET: item = getHelmet(reg, rand, quality); break;
		case CHEST: item = getChest(reg, rand, quality); break;
		case LEGS: item = getLegs(reg, rand, quality); break;
		case FEET: item = getBoots(reg, rand, quality); break;
		case PICK: item = getPick(reg, rand, quality); break;
		case AXE: item = getAxe(reg, rand, quality); break;
		case SHOVEL: item = getShovel(reg, rand, quality); break;	
		default: item = getSword(reg, rand, quality);
		}
		
		Loot.setRarity(item, Rarity.RARE);
		return item;
	}
	
	public static ItemStack getRandomArmour(RegistryAccess reg, RandomSource rand, Quality quality){
		switch(rand.nextInt(4)){
		case 0: return getRandomItem(reg, Equipment.HELMET, rand, quality);
		case 1: return getRandomItem(reg, Equipment.CHEST, rand, quality);
		case 2: return getRandomItem(reg, Equipment.LEGS, rand, quality);
		case 3: return getRandomItem(reg, Equipment.FEET, rand, quality);
		default: return getRandomItem(reg, Equipment.HELMET, rand, quality);
		}
	}
	
	public static ItemStack getRandomTool(RegistryAccess reg, RandomSource rand, Quality quality){
		switch(rand.nextInt(3)){
		case 0: return getRandomItem(reg, Equipment.PICK, rand, quality);
		case 1: return getRandomItem(reg, Equipment.AXE, rand, quality);
		case 2: return getRandomItem(reg, Equipment.SHOVEL, rand, quality);
		default: return getRandomItem(reg, Equipment.PICK, rand, quality);
		}
	}
	
	private static ItemStack getShovel(RegistryAccess reg, RandomSource rand, Quality quality){
		ItemStack item;
		if(quality == Quality.DIAMOND){
			item = new ItemStack(Items.DIAMOND_SHOVEL);
			
			Enchant.apply(reg, item, 
					List.of(
					EnchantLevel.of(Enchant.EFFICIENCY, 3 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
			));

			Loot.setItemName(item, "Soul Spade");
			return item;
		} else {
			item = new ItemStack(Items.IRON_SHOVEL);
			Enchant.apply(reg, item, 
					List.of(
					EnchantLevel.of(Enchant.EFFICIENCY, 1 + rand.nextInt(2)),
					EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
			));
			
			Loot.setItemName(item, "Grave Spade");
			return item;
		}
	}
	
	private static ItemStack getAxe(RegistryAccess reg, RandomSource rand, Quality quality){
		
		ItemStack item;
		if(quality == Quality.DIAMOND){
			item = new ItemStack(Items.DIAMOND_AXE);
			Enchant.apply(reg, item, 
					List.of(
					EnchantLevel.of(Enchant.EFFICIENCY, 3 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
			));

			Loot.setItemName(item, "Crystal Head Axe");
			return item;
		} else {
			item = new ItemStack(Items.IRON_AXE);
			Enchant.apply(reg, item, 
					List.of(
					EnchantLevel.of(Enchant.EFFICIENCY, 1 + rand.nextInt(2)),
					EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
			));
			Loot.setItemName(item, "Woodland Hatchet");
			return item;
		}
	}
	
	private static ItemStack getPick(RegistryAccess reg, RandomSource rand, Quality quality){
		
		ItemStack item;
		
		if(quality == Quality.DIAMOND){
			item = new ItemStack(Items.DIAMOND_PICKAXE);

			Enchant.apply(reg, item, 
					List.of(
					EnchantLevel.of(Enchant.EFFICIENCY, 3 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
			));

			if(rand.nextInt(10) == 0 && Enchant.has(reg, Enchant.SILKTOUCH)){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.SILKTOUCH));
				Loot.setItemName(item, "Crystal Pick of Precision");
				return item;
			}
			if(rand.nextInt(10) == 0 && Enchant.has(reg, Enchant.FORTUNE)){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.FORTUNE, 2 + rand.nextInt(2)));
				Loot.setItemName(item, "Crystal Pick of Prospecting");
				return item;
			}
			
			if(Config.ofBoolean(Config.MENDING_LOOT) && rand.nextInt(5) == 0 && Enchant.has(reg, Enchant.MENDING)){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.MENDING));
			}
			
			Loot.setItemName(item, "Crystal Pick");
			return item;
		} else {
			item = new ItemStack(Items.IRON_PICKAXE);
			Enchant.apply(reg, item, 
					List.of(
					EnchantLevel.of(Enchant.EFFICIENCY, 1 + rand.nextInt(2)),
					EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
			));
			if(rand.nextInt(10) == 0 && Enchant.has(reg, Enchant.SILKTOUCH)){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.SILKTOUCH));
				Loot.setItemName(item, "Case Hardened Pick of Precision");
				return item;
			}
			if(rand.nextInt(10) == 0 && Enchant.has(reg, Enchant.FORTUNE)){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.FORTUNE, 1 + rand.nextInt(3)));
				Loot.setItemName(item, "Case Hardened Pick of Prospecting");
				return item;
			}
			
			if(Config.ofBoolean(Config.MENDING_LOOT) && Enchant.has(reg, Enchant.MENDING) && rand.nextInt(5) == 0){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.MENDING));
			}
			
			Loot.setItemName(item, "Case Hardened Pick");
			return item;
		}
		
		
	}
	
	private static ItemStack getSword(RegistryAccess reg, RandomSource rand, Quality quality){
		
		ItemStack item;
		if (quality == Quality.DIAMOND){
			item = new ItemStack(Items.DIAMOND_SWORD);
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.SHARPNESS, 3 + rand.nextInt(3)));
			if(rand.nextInt(10) == 0){
				Enchant.apply(reg, item, List.of(
						EnchantLevel.of(Enchant.LOOTING, 2 + rand.nextInt(2)),
						EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
						));
				Loot.setItemName(item, "Eldritch Blade of Plundering");
				Loot.setItemLore(item, "The loot taker", TextFormat.DARKGREEN);
				return item;
			}
			if(rand.nextInt(10) == 0){
				Enchant.apply(reg, item, List.of(
						EnchantLevel.of(Enchant.FIREASPECT, 2 + rand.nextInt(2)),
						EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand))
						));
				Loot.setItemName(item, "Eldritch Blade of the Inferno");
				Loot.setItemLore(item, "From the fiery depths", TextFormat.DARKGREEN);
				return item;
			}
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.UNBREAKING, quality == Quality.DIAMOND ? 3 : 1 + rand.nextInt(2)),
					EnchantLevel.of(Enchant.MENDING)
					));
			Loot.setItemName(item, "Eldritch Blade");
			Loot.setItemLore(item, "Rune Etched", TextFormat.DARKGREEN);
			return item;
		} else {
			item = new ItemStack(Items.IRON_SWORD);
			if(rand.nextBoolean()){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.SHARPNESS, 1));
			}
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.UNBREAKING, 3),
					EnchantLevel.of(Enchant.MENDING)
					));
			Loot.setItemName(item, "Tempered Blade");
			Loot.setItemLore(item, "Highly Durable", TextFormat.DARKGREEN);
			return item;
		}
		
	}
	
	private static ItemStack getBow(RegistryAccess reg, RandomSource rand, Quality quality){
		
		ItemStack item = new ItemStack(Items.BOW);
		
		switch(quality){
		case WOOD:
		case STONE:
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.POWER, 1 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.UNBREAKING, 1)
					));
			Loot.setItemName(item, "Yew Longbow");
			Loot.setItemLore(item, "Superior craftsmanship", TextFormat.DARKGREEN);
			return item;
		case COPPER:
		case IRON:
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.POWER, 1 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.UNBREAKING, 1 + rand.nextInt(3))
					));
			Loot.setItemName(item, "Laminated Bow");
			Loot.setItemLore(item, "Highly polished", TextFormat.DARKGREEN);
			return item;
		case GOLD:
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.POWER, 2 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.UNBREAKING, 1 + rand.nextInt(3))
					));
			if(rand.nextBoolean()){
				Enchant.apply(reg, item, EnchantLevel.of(Enchant.INFINITY));
			}
			Loot.setItemName(item, "Recurve Bow");
			Loot.setItemLore(item, "Beautifully crafted", TextFormat.DARKGREEN);
			return item;
		case DIAMOND:
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.POWER, 3 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.FLAME),
					EnchantLevel.of(Enchant.UNBREAKING, 3),
					EnchantLevel.of(Enchant.INFINITY),
					EnchantLevel.of(Enchant.MENDING)
					));
			Loot.setItemName(item, "Eldritch Bow");
			Loot.setItemLore(item, "Warm to the touch", TextFormat.DARKGREEN);
			return item;
		case NETHERITE:
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.POWER, 5),
					EnchantLevel.of(Enchant.FLAME),
					EnchantLevel.of(Enchant.UNBREAKING, 3),
					EnchantLevel.of(Enchant.INFINITY),
					EnchantLevel.of(Enchant.MENDING)
					));
			Loot.setItemName(item, "Eldritch Bow");
			Loot.setItemLore(item, "Warm to the touch", TextFormat.DARKGREEN);
			return item;
		default:
			return item;
		}
	}
	
	private static ItemStack getHelmet(RegistryAccess reg, RandomSource rand, Quality quality){
		ItemStack item;
		
		String canonical = "";
		
		switch(quality){
		case WOOD:
			item = new ItemStack(Items.LEATHER_HELMET);
			ItemArmour.dyeArmor(item, rand.nextInt(256), rand.nextInt(255), rand.nextInt(255));
			canonical = "Bonnet";
			break;
		case STONE:
			item = new ItemStack(Items.CHAINMAIL_HELMET);
			canonical = "Coif";
			break;
		case COPPER:
		case IRON:
		case GOLD:
			item = new ItemStack(Items.IRON_HELMET);
			canonical = "Sallet";
			break;
		case DIAMOND:
			item = new ItemStack(Items.DIAMOND_HELMET);
			canonical = "Helm";
			break;
		case NETHERITE:
			item = new ItemStack(Items.NETHERITE_HELMET);
			canonical = "Visor";
			break;
		default:
			item = new ItemStack(Items.LEATHER_HELMET);
		}
		
		
		String suffix = "";

		if(rand.nextInt(20) == 0){
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.PROTECTION, getProtectionLevel(quality, rand)),
					EnchantLevel.of(Enchant.RESPIRATION, 1 + rand.nextInt(3)),
					EnchantLevel.of(Enchant.AQUAAFFINITY)
					));
			suffix = "of Diving";
		} else if(rand.nextInt(5) == 0) {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.FIREPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Warding";
		} else if(rand.nextInt(5) == 0) {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.BLASTPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Integrity";
		} else if(rand.nextInt(3) == 0){
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROJECTILEPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Deflection";
		} else {		
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Defense";
		}
		
		if(rand.nextInt(5) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand)));
		if(rand.nextInt(20) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.MENDING));
		
		String name = getArmourPrefix(quality) + " " + canonical + " " + suffix;
		Loot.setItemName(item, name);
		return item;
	}
	
	
	private static ItemStack getBoots(RegistryAccess reg, RandomSource rand, Quality quality){
		ItemStack item;
		
		String canonical = "";
		
		switch(quality){
		case WOOD:
			item = new ItemStack(Items.LEATHER_BOOTS);
			ItemArmour.dyeArmor(item, rand.nextInt(256), rand.nextInt(255), rand.nextInt(255));
			canonical = "Shoes";
			break;
		case STONE:
			item = new ItemStack(Items.CHAINMAIL_BOOTS);
			canonical = "Greaves";
			break;
		case COPPER:
		case IRON:
		case GOLD:
			item = new ItemStack(Items.IRON_BOOTS);
			canonical = "Sabatons";
			break;
		case DIAMOND:
			item = new ItemStack(Items.DIAMOND_BOOTS);
			canonical = "Boots";
			break;
		case NETHERITE:
			item = new ItemStack(Items.NETHERITE_BOOTS);
			canonical = "Stompers";
			break;
		default:
			item = new ItemStack(Items.LEATHER_BOOTS);
			canonical = "Shoes";
		}

		String suffix = "";
		
		if(rand.nextInt(5) == 0){
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.BLASTPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Warding";
		} else if(rand.nextInt(5) == 0) {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.FIREPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Flamewarding";
		} else if(rand.nextInt(5) == 0){
			Enchant.apply(reg, item, List.of(
					EnchantLevel.of(Enchant.PROTECTION, getProtectionLevel(quality, rand)),
					EnchantLevel.of(Enchant.FEATHERFALLING, quality == Quality.DIAMOND ? 4 : 1 + rand.nextInt(3))
					));
			suffix = "of Lightness";
		} else if(rand.nextInt(3) == 0){
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROJECTILEPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Deflection";
		} else {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Defense";
		}
		
		if(rand.nextInt(5) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand)));
		if(rand.nextInt(20) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.MENDING));
		
		String name = getArmourPrefix(quality) + " " + canonical + " " + suffix;
		Loot.setItemName(item, name);
		return item;
	}
	
	
	private static ItemStack getLegs(RegistryAccess reg, RandomSource rand, Quality quality){
		ItemStack item;
		
		String canonical = "";
		
		switch(quality){
		case WOOD:
			item = new ItemStack(Items.LEATHER_LEGGINGS);
			ItemArmour.dyeArmor(item, rand.nextInt(256), rand.nextInt(255), rand.nextInt(255));
			canonical = "Pantaloons";
			break;
		case STONE:
			item = new ItemStack(Items.CHAINMAIL_LEGGINGS);
			canonical = "Chausses";
			break;
		case COPPER:
		case IRON:
		case GOLD:
			item = new ItemStack(Items.IRON_LEGGINGS);
			canonical = "Leg-plates";
			break;
		case DIAMOND:
			item = new ItemStack(Items.DIAMOND_LEGGINGS);
			canonical = "Leggings";
			break;
		case NETHERITE:
			item = new ItemStack(Items.NETHERITE_BOOTS);
			canonical = "Leg-guards";
			break;
		default:
			item = new ItemStack(Items.LEATHER_LEGGINGS);
		}

		String suffix = "";
		
		if(rand.nextInt(5) == 0){
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.BLASTPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Integrity";
		} else if(rand.nextInt(3) == 0) {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.FIREPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Warding";
		} else if(rand.nextInt(3) == 0){
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROJECTILEPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Deflection";
		} else {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Defense";
		}
		
		if(rand.nextInt(5) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand)));
		if(rand.nextInt(20) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.MENDING));
		
		String name = getArmourPrefix(quality) + " " + canonical + " " + suffix;
		Loot.setItemName(item, name);
		return item;
	}
	
	private static ItemStack getChest(RegistryAccess reg, RandomSource rand, Quality quality){
		ItemStack item;
		
		String canonical = "";
		
		switch(quality){
		case WOOD:
			item = new ItemStack(Items.LEATHER_CHESTPLATE);
			ItemArmour.dyeArmor(item, rand.nextInt(256), rand.nextInt(255), rand.nextInt(255));
			canonical = "Tunic";
			break;
		case STONE:
			item = new ItemStack(Items.CHAINMAIL_CHESTPLATE);
			canonical = "Hauberk";
			break;
		case COPPER:
		case IRON:
		case GOLD:
			item = new ItemStack(Items.IRON_CHESTPLATE);
			canonical = "Cuirass";
			break;
		case DIAMOND:
			item = new ItemStack(Items.DIAMOND_CHESTPLATE);
			canonical = "Plate";
			break;
		case NETHERITE:
			item = new ItemStack(Items.NETHERITE_CHESTPLATE);
			canonical = "Soul cage";
			break;
		default:
			item = new ItemStack(Items.LEATHER_CHESTPLATE);
			canonical = "Tunic";
		}

		String suffix = "";
		
		if(rand.nextInt(5) == 0){
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.BLASTPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Integrity";
		} else if(rand.nextInt(3) == 0) {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.FIREPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Warding";
		} else if(rand.nextInt(3) == 0){
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROJECTILEPROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Deflection";
		} else {
			Enchant.apply(reg, item, EnchantLevel.of(Enchant.PROTECTION, getProtectionLevel(quality, rand)));
			suffix = "of Defense";
		}
		
		if(rand.nextInt(5) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.UNBREAKING, getUnbreakingLevel(quality, rand)));
		if(rand.nextInt(20) == 0) Enchant.apply(reg, item, EnchantLevel.of(Enchant.MENDING));
		
		String name = getArmourPrefix(quality) + " " + canonical + " " + suffix;
		Loot.setItemName(item, name);
		return item;
	}
	
	private static int getUnbreakingLevel(Quality quality, RandomSource rand){
		return quality == Quality.DIAMOND ? 3 : 1 + rand.nextInt(2);
	}
	
	private static int getProtectionLevel(Quality quality, RandomSource rand){
		
		int value = 1;
		
		switch(quality){
		case WOOD:
			if(rand.nextInt(3) == 0){
				value++;
			}
			break;
		case STONE:
			if(rand.nextBoolean()){
				value++;
			}
			break;
		case COPPER:
		case IRON:
		case GOLD:
			value += rand.nextInt(3);
			break;
		case DIAMOND:
		case NETHERITE:
			value += 2 + rand.nextInt(2);
			break;
		}
		
		return value;
	}
	
	private static String getArmourPrefix(Quality quality){
		
		switch(quality){
		case WOOD: return "Surplus";
		case STONE: return "Riveted";
		case COPPER: return "Tarnished";
		case IRON: return "Gothic";
		case GOLD: return "Jewelled";
		case DIAMOND: return "Crystal";
		case NETHERITE: return "Ornate";
		default: return "Strange";
		}
	}

	@Override
	public ItemStack getLootItem(RandomSource rand, Difficulty diff) {
		return getRandomItem(reg, Equipment.values()[rand.nextInt(Equipment.values().length)], rand, Quality.get(diff));
	}		
}
