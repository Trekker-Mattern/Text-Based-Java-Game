package com.textbasedgame.Moves;
import java.util.Set;

/**
 * SpartanKick
 */
public class SpartanKick extends Move {

	public SpartanKick() {
		super(MoveType.PHYSICAL, null);
		setBasePower(40);
		setName("Spartan Kick");
		tags = Set.of("Physical", "Blunt", "Weak", "Strength", "Feint", "Stun", "Spartan");
	}
}
