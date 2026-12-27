package com.textbasedgame.items.handItems;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.textbasedgame.items.genericItems.holdables;


public class club extends holdables {
    private final int damage;
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Strength", "Blunt", "Club", "Wood"));

	//TODO: Finish this
    public club(){
		setMoveList(new ArrayList<Move>( ));
        damage = (int)createDamage();
        setPrice(30);
        setName("Club");
        setDMGType(damageTypes.STRENGTH);
        
    }
    public club(Quality qual){
        setQuality(qual);
        damage = (int)createDamage();
        setPrice(30);
        setName("Club");
        setDMGType(damageTypes.STRENGTH);

    }
    @Override
    public int getItemDamage() {
        return damage;
    }
    @Override
    public String getAttackString() {
        return "bonk";
    }
    @Override
    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public void printInfo() {}
}
