package com.textbasedgame.Moves;
import java.util.Set;

/**
 * SpartanKick
 */
public class SpartanKick extends Move {

	public SpartanKick() {
		super(MoveType.PHYSICAL, null);
		setBasePower(20);
		setName("Slash");
		tags = Set.of("Physical", "Stabbing", "Weak", "Strength", "Feint", "Stun");
	}
}
