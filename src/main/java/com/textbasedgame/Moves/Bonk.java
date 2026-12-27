package com.textbasedgame.Moves;

import java.util.Set;
/**
 * Bonk
 */
public class Bonk extends Move {
	public Bonk() {
		super(MoveType.PHYSICAL, null);
		setBasePower(110);
		setName("Bonk");
		tags = Set.of("Physical", "Blunt", "Hitting", "Strong", "Strength", "Club", "Stun");
	}
	
}
