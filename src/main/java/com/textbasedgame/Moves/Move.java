package com.textbasedgame.Moves;

import java.util.Set;

import com.google.errorprone.annotations.ForOverride;
import com.textbasedgame.monsters.monster;

public class Move {
	public enum MoveType { PHYSICAL, RANGED, STATUS, MULTI_HIT, SELF, MAGIC }
	public enum StatusType { FIRE, FATIGUE, PLAGUE, DAMP, ROOT, ARMOR, STRENGTH, INTELLIGENCE, AGILITY }

	protected Set<String> tags;
	private MoveType move_type;
	private StatusType status_type;
	private int basePower;
	private String description;

	protected String name;

	@ForOverride 
	public void useMove(monster m) {printUseMove();}
	@ForOverride
	public void printUseMove(){}

	public MoveType getMoveType() {
		return move_type;
	}
	public StatusType getStatusType() {
		return status_type;
	}
	public Set<String> getTags(){
		return tags;
	}
	/**
	 * @return gets the name of the move as a String
	 */
	public String toString(){ return name; }
	public String getName() { return name; }
	public void setName(String n) { this.name = n; }
	
	public int getBasePower() { return basePower; }
	public void setBasePower(int bp) { this.basePower = bp; }
	public void setDescription(String desc) { this.description = desc; }
	public String getDescription() { return description; }


	public Move(MoveType mt, StatusType st) {
		this.move_type = mt;
		this.status_type = st;
	}
}
