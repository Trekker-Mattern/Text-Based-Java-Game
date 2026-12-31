package com.textbasedgame.Moves;
import java.util.Set;

import com.textbasedgame.monsters.monster;
import com.textbasedgame.playerFiles.PlayerBuffs;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;

/**
 * HiltHit
 */
public class HiltHit extends Move {
	private final int strengthDebuffAmount = 2;
	private final int turns = 2;
	private static final String description = "A weak attack that hits the enemy with the hilt of your weapon stunning them momentarily. This reduces their strength for a few turns.";

	public HiltHit() {
		super(MoveType.PHYSICAL, null);
		setBasePower(20);
		setName("Hilt Hit");
		tags = Set.of("Physical", "Stabbing", "Weak", "Strength", "Feint", "Stun");
		setDescription(description);
	}

	@Override
	public void useMove(monster m) {
		super.useMove(m);
		PlayerBuffs.applyBuff(m.combatBuffs, buffTypes.STRENGTH, strengthDebuffAmount, turns);
	}

	@Override
	public void printUseMove() {
		super.printUseMove();
		System.out.println("You hit the enemy with the hilt of your weapon, stunning them and reducing their strength for " + turns + " turns.");
		System.out.println("Monster Strength -" + strengthDebuffAmount);
	}

}
