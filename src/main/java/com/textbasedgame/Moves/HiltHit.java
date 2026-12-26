package com.textbasedgame.Moves;
import java.util.Set;

/**
 * HiltHit
 */
public class HiltHit extends Move {
	public HiltHit() {
		super(MoveType.PHYSICAL, null);
		setBasePower(20);
		setName("Slash");
		tags = Set.of("Physical", "Stabbing", "Weak", "Strength", "Feint", "Stun");
	}
}
