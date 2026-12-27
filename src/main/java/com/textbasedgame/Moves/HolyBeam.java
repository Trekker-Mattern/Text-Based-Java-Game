package com.textbasedgame.Moves;
import java.util.Set;

/**
 * HolyBeam
 */
public class HolyBeam extends Move {

	public HolyBeam() {
		super(MoveType.MAGIC, null);
		setBasePower(100);
		setName("Beam");
		tags = Set.of( "Holy", "Intelligence", "Ranged", "Beam");
	}

}
