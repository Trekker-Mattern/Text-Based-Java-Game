package com.textbasedgame.Moves;
import java.util.Set;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.monsters.monster;
import com.textbasedgame.playerFiles.PlayerBuffs;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;

/**
 * HolyBeam
 */
public class HolyBeam extends Move {
	private final int healthRegenAmount = 2;

	public HolyBeam() {
		super(MoveType.MAGIC, null);
		setBasePower(100);
		setName("Holy Beam");
		tags = Set.of( "Holy", "Intelligence", "Ranged", "Beam");
	}

	@Override
	public void printUseMove() {
	    super.printUseMove();
		gui.printOnGameSide("You blast the enemy with holy light taking some devine power to heal yourself.");
		gui.printOnGameSide("Health Regeneration +" + healthRegenAmount);
	}

	@Override
	public void useMove(monster m) {
	    super.useMove(m);
		PlayerBuffs.applyBuff(buffTypes.HEALTH_REGENERATION, healthRegenAmount, 1);
	}

}
