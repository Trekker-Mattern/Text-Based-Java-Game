package com.textbasedgame.Moves;

import java.util.Set;
/**
 * Starspray
 */
public class Starspray extends Move {

	public Starspray() {
		super(MoveType.MAGIC, null);
		setBasePower(85);
		setName("Starspray");
		tags = Set.of("Magic", "Wizardry", "Intelligence", "Ranged");
	}
}
