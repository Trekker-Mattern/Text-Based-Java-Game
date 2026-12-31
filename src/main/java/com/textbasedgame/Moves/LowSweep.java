package com.textbasedgame.Moves;

import java.util.Set;
import com.textbasedgame.monsters.monster;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.playerFiles.PlayerBuffs;

import com.textbasedgame.GUI.gui;
/**
 * LowSweep
 */
public class LowSweep extends Move {
	private final int agilityDebuffAmount = 2;
	private static final int turns = 2;
	private static final String description = "A low sweeping attack that knocks the enemy off balance, reducing their agility for" + turns + " turns.";

	public LowSweep() {
		super(MoveType.PHYSICAL, null);
		setBasePower(60);
		setName("Low Sweep");
		tags = Set.of("Physical", "Sweeping", "Strong", "Strength");
		setDescription(description);
	}
	
	public void printUseMove() {
		super.printUseMove();
		gui.printOnGameSide("You sweep the enemy's legs out from under them, causing them to lose balance momentarily ");
		gui.printOnGameSide("Monster Agility -" + agilityDebuffAmount);

	}

	@Override
	public void useMove(monster m) {
		super.useMove(m);
		PlayerBuffs.applyBuff(m.combatBuffs, buffTypes.AGILITY, agilityDebuffAmount, turns);
	}
}
