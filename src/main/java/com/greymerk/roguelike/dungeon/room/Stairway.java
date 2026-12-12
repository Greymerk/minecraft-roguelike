package com.greymerk.roguelike.dungeon.room;

import com.greymerk.roguelike.dungeon.cell.Cell;
import com.greymerk.roguelike.dungeon.cell.CellManager;
import com.greymerk.roguelike.dungeon.cell.CellState;
import com.greymerk.roguelike.dungeon.fragment.Fragment;
import com.greymerk.roguelike.dungeon.fragment.parts.CellSupport;
import com.greymerk.roguelike.editor.Cardinal;
import com.greymerk.roguelike.editor.Coord;
import com.greymerk.roguelike.editor.Fill;
import com.greymerk.roguelike.editor.IWorldEditor;
import com.greymerk.roguelike.editor.blocks.Air;
import com.greymerk.roguelike.editor.blocks.Candle;
import com.greymerk.roguelike.editor.blocks.stair.IStair;
import com.greymerk.roguelike.editor.boundingbox.BoundingBox;
import com.greymerk.roguelike.editor.boundingbox.IBounded;

import net.minecraft.util.RandomSource;

public class Stairway extends AbstractRoom implements IRoom {
	
	@Override
	public void generate(IWorldEditor editor) {
		RandomSource rand = editor.getRandom(getWorldPos());
		Coord origin = this.worldPos.copy();
		this.fillWalls(editor, rand, origin.copy());
		buildCell(editor, rand, origin, direction, true);
		Coord middleCell = origin.copy().add(direction, 6).add(Cardinal.DOWN, 6);
		buildCell(editor, rand, middleCell, Cardinal.reverse(direction), true);
		Coord bottomCell = origin.copy().add(direction, 12).add(Cardinal.DOWN, 10);
		buildCell(editor, rand, bottomCell, Cardinal.reverse(direction), false);
		this.buildSteps(editor, rand, origin.copy());
		this.addDoors(editor, rand);
	}

	private void fillWalls(IWorldEditor editor, RandomSource rand, Coord origin) {
		for(Cardinal o : Cardinal.orthogonal(direction)) {
			for(int i = 0; i < 10; ++i) {
				BoundingBox.of(origin).add(o, 2).add(direction, i - 1).add(Cardinal.DOWN, i + 1)
				.grow(Cardinal.UP, 5)
				.fill(editor, rand, theme.getPrimary().getWall());
			}
		}
	}

	private void addDoors(IWorldEditor editor, RandomSource rand) {
		Fragment.generate(Fragment.ARCH, editor, rand, settings, worldPos, Cardinal.reverse(direction));
		this.generateExits(editor, rand);
	}
	
	private void buildSteps(IWorldEditor editor, RandomSource rand, Coord origin) {
		for(int i = 0; i < 10; ++i) {
			this.oneStep(editor, rand, origin, i);
		}
	}
	
	private void oneStep(IWorldEditor editor, RandomSource rand, Coord origin, int step) {
		IStair stair = theme.getPrimary().getStair();
		
		BoundingBox.of(origin.copy()).add(direction, 2 + step).add(Cardinal.UP, 3 - step)
		.grow(Cardinal.DOWN, 3).grow(Cardinal.orthogonal(direction))
		.fill(editor, rand, Air.get());
		
		BoundingBox.of(origin.copy()).add(direction, 2 + step).add(Cardinal.UP, 3 - step)
		.grow(Cardinal.orthogonal(direction))
		.fill(editor, rand, theme.getPrimary().getWall());
		
		for(Cardinal o : Cardinal.orthogonal(direction)) {
			Coord pos = origin.copy().add(direction, 2 + step).add(Cardinal.UP, 2 - step).add(o);
			stair.setOrientation(Cardinal.reverse(o), true);
			stair.set(editor, rand, pos);
		}
		
		BoundingBox.of(origin.copy()).add(Cardinal.DOWN, 1 + step).add(direction, step - 2)
		.grow(direction, 4).grow(Cardinal.orthogonal(direction))
		.fill(editor, rand, Air.get());
		
		BoundingBox.of(origin.copy()).add(Cardinal.DOWN, 1 + step).add(direction, step - 2)
		.grow(Cardinal.orthogonal(direction)).fill(editor, rand, theme.getPrimary().getWall());
		
		
		BoundingBox.of(origin.copy()).add(Cardinal.DOWN, 1 + step).add(direction, step - 1)
		.grow(Cardinal.orthogonal(direction)).forEach(pos -> {
			stair.setOrientation(direction, false).set(editor, rand, pos);	
		});
	}
	
	private void buildCell(IWorldEditor editor, RandomSource rand, Coord origin, Cardinal cellEntry, boolean candles) {
		IStair stair = theme.getPrimary().getStair();
		CellSupport.generate(editor, rand, theme, origin.copy());
		
		BoundingBox.of(origin).grow(Cardinal.directions, 2).grow(Cardinal.UP, 3).fill(editor, rand, Air.get());
		
		BoundingBox.of(origin).grow(Cardinal.directions).add(Cardinal.DOWN).fill(editor, rand, theme.getPrimary().getFloor());
		
		BoundingBox.of(origin).add(Cardinal.UP, 4).grow(Cardinal.directions).fill(editor, rand, theme.getPrimary().getWall(), Fill.SOLID);
		
		for(Cardinal dir : Cardinal.directions) {
			BoundingBox.of(origin).add(Cardinal.DOWN).add(dir, 2).grow(Cardinal.orthogonal(dir), 2)
			.fill(editor, rand, theme.getPrimary().getWall());
			
			BoundingBox.of(origin).add(dir, 3).grow(Cardinal.DOWN).grow(Cardinal.orthogonal(dir), 2).grow(Cardinal.UP, 3)
			.fill(editor, rand, theme.getPrimary().getWall(), Fill.SOLID);
		}
		
		BoundingBox.of(origin).add(cellEntry, 3).add(Cardinal.DOWN).grow(Cardinal.orthogonal(cellEntry), 2)
		.fill(editor, rand, theme.getPrimary().getFloor());
		
		for(Cardinal dir : Cardinal.directions) {
			BoundingBox.of(origin).add(dir, 2).add(Cardinal.left(dir), 2).grow(Cardinal.UP)
			.fill(editor, rand, theme.getPrimary().getPillar());
			
			theme.getPrimary().getWall().set(editor, rand, origin.copy().add(dir, 2).add(Cardinal.left(dir), 2).add(Cardinal.UP, 2));
			
			BoundingBox.of(origin).add(dir, 2).add(Cardinal.left(dir), 2).add(Cardinal.UP, 3).grow(Cardinal.right(dir), 3)
			.fill(editor, rand, theme.getPrimary().getWall());
			
			Cardinal.orthogonal(dir).forEach(o -> {
				stair.setOrientation(Cardinal.reverse(o), true)
				.set(editor, rand, origin.copy().add(dir, 2).add(Cardinal.UP, 2).add(o));
			});
		}
		
		if(candles) {
			Cardinal.orthogonal(cellEntry).forEach(o -> {
				BoundingBox.of(origin).add(o, 2).grow(Cardinal.orthogonal(o))
				.forEach(pos -> {
					if(rand.nextBoolean()) Candle.generate(editor, rand, pos);
				});
			});
			for(Cardinal o : Cardinal.orthogonal(cellEntry)) {				
				BoundingBox.of(origin).add(o, 2).grow(Cardinal.orthogonal(o)).forEach(pos -> {
					if(rand.nextBoolean()) Candle.generate(editor, rand, pos);
				});
			}
		}
	}

	@Override
	public CellManager getCells(Cardinal dir) {
		Coord origin = Coord.ZERO;
		CellManager cells = new CellManager();

		cells.add(Cell.of(origin.copy(), CellState.OBSTRUCTED, this).addWalls(Cardinal.orthogonal(dir)));
		cells.add(Cell.of(origin.copy().add(dir), CellState.OBSTRUCTED, this).addWalls(Cardinal.orthogonal(dir)));
		cells.add(Cell.of(origin.copy().add(dir, 2), CellState.OBSTRUCTED, this).addWalls(Cardinal.orthogonal(dir)).addWall(dir));
		
		cells.add(Cell.of(origin.copy().add(Cardinal.DOWN), CellState.OBSTRUCTED, this).addWall(Cardinal.reverse(dir)).addWalls(Cardinal.orthogonal(dir)));
		cells.add(Cell.of(origin.copy().add(Cardinal.DOWN).add(dir), CellState.OBSTRUCTED, this).addWalls(Cardinal.orthogonal(dir)));
		
		cells.add(Cell.of(origin.copy().add(Cardinal.DOWN).add(dir, 2), CellState.OBSTRUCTED, this));
		cells.add(Cell.of(origin.copy().add(Cardinal.DOWN).add(dir, 3), CellState.POTENTIAL, this));
		for(Cardinal o : Cardinal.orthogonal(dir)) {
			cells.add(Cell.of(origin.copy().add(Cardinal.DOWN).add(dir, 2).add(o), CellState.POTENTIAL, this));
		}
		
		return cells;
	}

	@Override
	public IBounded getBoundingBox(Coord origin, Cardinal dir) {
		return BoundingBox.of(origin)
				.grow(Cardinal.reverse(dir), 3)
				.grow(dir, 15)
				.grow(Cardinal.orthogonal(dir), 4)
				.grow(Cardinal.UP, 6)
				.grow(Cardinal.DOWN, 10);
	}
	

	@Override
	public String getName() {
		return Room.STAIRWAY.name();
	}
}
