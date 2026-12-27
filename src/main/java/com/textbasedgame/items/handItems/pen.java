package com.textbasedgame.items.handItems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.Moves.*;
import com.textbasedgame.items.genericItems.holdables;
import com.textbasedgame.monsters.monster;
import com.textbasedgame.util.TrekkerMath;

public class pen extends holdables{
    private int damage;
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Pen", "Strength", "Sharp", "Slicing", "Intelligence", "Stabbing"));
    private boolean isPen = false;
    private int baseDmg;
    // penDmg = 1

    public pen(){
        setMoveList(new ArrayList<Move>(Arrays.asList(new PenMove(), new Slash())));
        damage = (int)(createDamage()*1.2);
        setPrice(40);
        setName("Pen");
        setDMGType(damageTypes.INTELLIGENCE);
        baseDmg = damage;

        if(TrekkerMath.randomInt(1,0) == 1){
            isPen = false;
        }
        else{
            damage = 1;
            isPen = true;
        }
        
    }
    public pen(Quality qual){
        setQuality(qual);
        damage = (int)(createDamage()*1.2);
        setPrice(40);
        setName("Pen");
        setDMGType(damageTypes.INTELLIGENCE);
        baseDmg = damage;
    }
    @Override
    public int getItemDamage(){
        return damage;
    }
    @Override
    public void attackEffects(monster m){
        
        if(TrekkerMath.randomInt(1,0) == 1){
            if(isPen){gui.printOnGameSide("The Pen transforms into a formidable sword!");}
            damage = baseDmg;
            isPen = false;
        }
        else{
            if(!isPen){gui.printOnGameSide("Your sword rapidly shrinks back into its natural pen state...");}
            damage = 1;
            isPen = true;
        }

    }
    @Override
    public String getAttackString() {
        return "slashes with a transformed writing apparatus";
    }
    @Override
    protected Set<String> getTagsSet() {
        return tags;
    } 
    @Override
    public void printInfo() {}

	/**
	 * Pen Specific Move -- Draw - 0 DMG, Maybe gives intelligence buff for a turn or something
	 */
	public class PenMove extends Move {
		public PenMove() {
			super(MoveType.SELF, StatusType.INTELLIGENCE);
			setBasePower(0);
			setName("Draw");
		}	
		
	}
}
