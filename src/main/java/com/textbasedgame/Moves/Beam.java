package com.textbasedgame.Moves;

import java.util.Set;
/**
 * Beam
 */
public class Beam extends Move{

	public Beam() {
		super(MoveType.MAGIC, null);
		setBasePower(95);
		setName("Beam");
		tags = Set.of("Magic", "Wizardry", "Intelligence", "Ranged", "Beam");
	}
}
