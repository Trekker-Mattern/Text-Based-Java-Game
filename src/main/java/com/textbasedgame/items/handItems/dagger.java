package com.textbasedgame.items.handItems;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import java.util.ArrayList;


import com.textbasedgame.items.genericItems.holdables;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;
import com.textbasedgame.Moves.*;


public class dagger extends holdables{

    private int damage;
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Dagger", "Strength", "Agility", "Sharp", "Slicing", "Stabbing"));

    public dagger(){
		setMoveList(new ArrayList<>(Arrays.asList(new Stab(), new Slash())));
        damage = (int)(0.7 * createDamage());
        buffs.add(new pair<>(buffTypes.AGILITY, (int)(2*getQualityEnum().getMultiplier())));
        setPrice(15);
        setName("Dagger");
        setDMGType(damageTypes.STRENGTH);
    }
    public dagger(Quality qual){
		setMoveList(new ArrayList<>(Arrays.asList(new Stab(), new Slash())));
        setQuality(qual);
        damage = (int)(0.7 * createDamage());
        buffs.add(new pair<>(buffTypes.AGILITY, (int)(2*getQualityEnum().getMultiplier())));
        setPrice(15);
        setName("Dagger");
        setDMGType(damageTypes.STRENGTH);
    }
    @Override
    public int getItemDamage(){
        return damage;
    }
    @Override
    public String getAttackString() {
        return "stab";
    }
    @Override    
    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public void printInfo() {}
}
