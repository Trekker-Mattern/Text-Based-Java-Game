package com.textbasedgame.Moves;
import java.util.Set;

/**
 * Slash
 */
public class Slash extends Move{
	public Slash() {
		super(MoveType.PHYSICAL, null);
		setBasePower(100);
		setName("Slash");
		tags = Set.of("Physical", "Sharp", "Slashing", "Bladed", "Strong", "Strength");
	}
}
