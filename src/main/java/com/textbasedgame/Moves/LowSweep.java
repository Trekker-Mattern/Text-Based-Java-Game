package com.textbasedgame.Moves;

import java.util.Set;
/**
 * LowSweep
 */
public class LowSweep extends Move {
	public LowSweep() {
		super(MoveType.PHYSICAL, null);
		setBasePower(80);
		setName("Low Sweep");
		tags = Set.of("Physical", "Sweeping", "Strong", "Strength");
	}
	
}
