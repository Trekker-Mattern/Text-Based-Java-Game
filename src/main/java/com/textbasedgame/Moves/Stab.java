package com.textbasedgame.Moves;
import java.util.Set;

/**
 * Stab
 */
public class Stab extends Move {
	public Stab() {
		super(MoveType.PHYSICAL, null);
		setBasePower(85);
		setName("Stab");
		tags = Set.of("Physical", "Sharp", "Stabbing", "Bladed");
	}
	
}
