package com.greymerk.roguelike.theme.themes;

import com.greymerk.roguelike.editor.MetaBlock;
import com.greymerk.roguelike.editor.blocks.slab.Slab;
import com.greymerk.roguelike.editor.blocks.stair.Stair;
import com.greymerk.roguelike.editor.factories.BlockWeightedRandom;
import com.greymerk.roguelike.theme.BlockSet;
import com.greymerk.roguelike.theme.IBlockSet;
import com.greymerk.roguelike.theme.ITheme;
import com.greymerk.roguelike.theme.Theme;

import net.minecraft.world.level.block.Blocks;

public class ThemeIce implements ITheme {

	@Override
	public IBlockSet getPrimary() {
		BlockWeightedRandom walls = new BlockWeightedRandom();
		walls.add(MetaBlock.of(Blocks.PACKED_ICE_BRICKS), 4);
		walls.add(MetaBlock.of(Blocks.PACKED_ICE), 2);
		walls.add(MetaBlock.of(Blocks.BRITTLE_ICE), 1);
		
		
		BlockSet ice = BlockSet.builder()
				.walls(walls)
				.stair(Stair.of(Stair.PACKED_ICE))
				.slab(Slab.of(Slab.PACKED_ICE))
				.pillar(walls)
				.build();
		
		return ice;
	}

	@Override
	public IBlockSet getSecondary() {
		return this.getPrimary();
	}

	@Override
	public String getName() {
		return Theme.ICE.name();
	}

}
