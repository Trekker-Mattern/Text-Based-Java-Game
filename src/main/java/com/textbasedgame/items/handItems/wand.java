package com.textbasedgame.items.handItems;

import java.util.Set;


import com.textbasedgame.items.genericItems.holdables;
import com.textbasedgame.Moves.*;

import java.util.HashSet;
import java.util.Arrays;
import java.util.ArrayList;

public class wand extends holdables {
    private int damage;
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Intelligence", "Staff", "Ranged", "Magic"));

    public wand(){
        setMoveList(new ArrayList<>(Arrays.asList(new Beam(), new Starspray())));
        damage = (int)(createDamage()*0.9);
        setPrice(10);
        setName("Wand");
        setDMGType(damageTypes.INTELLIGENCE);
    }
    public wand(Quality qual){
        setMoveList(new ArrayList<>(Arrays.asList(new Beam(), new Starspray())));
        setQuality(qual);
        damage = (int)(createDamage()*0.9);
        setPrice(10);
        setName("Wand");
        setDMGType(damageTypes.INTELLIGENCE);  
    }
    @Override
    public int getItemDamage(){
        return damage;
    }
    @Override
    public String getAttackString() {
        return "cast a spell on";
    }
    @Override
    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public void printInfo() {}
}
