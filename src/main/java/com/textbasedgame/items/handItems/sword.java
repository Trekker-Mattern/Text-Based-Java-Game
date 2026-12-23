package com.textbasedgame.items.handItems;

import java.util.Set;


import com.textbasedgame.items.genericItems.holdables;

import java.util.HashSet;
import java.util.Arrays;

public class sword extends holdables {

    private int damage;
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Sword", "Strength", "Sharp", "Slicing"));

    public sword(){
        damage = (int)(createDamage()*1.1);
        setPrice(30);
        setName("Sword");
        setDMGType(damageTypes.STRENGTH);
        
    }
    public sword(Quality qual){
        setQuality(qual);
        damage = (int)(createDamage()*1.1);
        setPrice(30);
        setName("Sword");
        setDMGType(damageTypes.STRENGTH);

    }
    @Override
    public int getItemDamage(){
        return damage;
    }
    @Override
    public String getAttackString() {
        return "slice";
    }
    @Override
    protected Set<String> getTagsSet() {
        return tags;
    } 
    @Override
    public void printInfo() {}
}