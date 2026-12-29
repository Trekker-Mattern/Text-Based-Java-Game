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
		setDescription("A defensive move that increases the user's armor.");
		tags = Set.of("Status", "Strong", "Strength", "Guard", "Defensive", "Armor");
	}

	@Override
	public void useMove(){
		
	}


}
