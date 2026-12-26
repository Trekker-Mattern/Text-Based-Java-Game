package com.textbasedgame.Moves;

import java.util.Set;
/**
 * Sideswipe
 */
public class Sideswipe extends Move {

	public Sideswipe() {
		super(MoveType.PHYSICAL, null);
		setBasePower(100);
		setName("Slash");
		tags = Set.of("Physical", "Sharp", "Slashing", "Bladed", "Strong", "Strength");
	}
}
