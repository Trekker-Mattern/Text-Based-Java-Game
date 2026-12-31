package com.textbasedgame.Moves;

import java.util.Set;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.monsters.monster;
import com.textbasedgame.playerFiles.PlayerBuffs;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
/**
 * Guard
 */
public class Guard extends Move{
	private final int armorGuardAmount = 5;

	public Guard() {
		super(MoveType.SELF, StatusType.ARMOR);
		setBasePower(0);
		setName("Guard");
		setDescription("A defensive move that increases the user's armor.");
		tags = Set.of("Status", "Strong", "Strength", "Guard", "Defensive", "Armor");
	}

	@Override
	public void useMove(monster m){
		super.useMove(m);
		PlayerBuffs.applyBuff(PlayerBuffs.combatBuffs, buffTypes.ARMOR, armorGuardAmount, 1);
	}
	@Override 
	public void printUseMove(){
		gui.printOnGameSide("You raise your weapon defensively, raising your defense by " + armorGuardAmount + "for a fight");
		gui.printOnGameSide("ARMOR +" + armorGuardAmount);
	}

	


}
