package com.textbasedgame.Moves;

import java.util.Set;
/**
 * Guard
 */
public class Guard extends Move{

	public Guard() {
		super(MoveType.SELF, StatusType.ARMOR);
		setBasePower(0);
		setName("Guard");
	}

}
