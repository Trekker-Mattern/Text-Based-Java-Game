package com.textbasedgame.items.handItems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.Moves.Move;
import com.textbasedgame.Moves.Slash;
import com.textbasedgame.Moves.SpartanKick;
import com.textbasedgame.Moves.Stab;
import com.textbasedgame.items.genericItems.holdables;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;
public class spartanSpear extends holdables{

    private int damage;
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Spartan Spear", "Strength", "Sharp", "Stabbing", "Impaling", "Long"));

    public spartanSpear(){
        setMoveList(new ArrayList<Move>(Arrays.asList(new Stab(), new Slash(), new SpartanKick())));
        damage = (int)(createDamage()*1.6);
        setPrice(50);
        setName("Spartan Spear");
        setDMGType(damageTypes.STRENGTH);
        buffs.add(new pair<>(buffTypes.STRENGTH, 3));
        buffs.add(new pair<>(buffTypes.AGILITY, 1));
    }
    public spartanSpear(Quality qual){
        setQuality(qual);
        damage =(int)(createDamage()*1.6);
        setPrice(50);
        setName("Spartan Spear");
        setDMGType(damageTypes.STRENGTH);
        buffs.add(new pair<>(buffTypes.STRENGTH, 3));
        buffs.add(new pair<>(buffTypes.AGILITY, 1));
    }
    @Override
    public int getItemDamage(){
        return damage;
    }
    @Override
    public String getAttackString() {
        return "impale";
    }
    @Override
    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public void printInfo() {
        gui.printOnGameSide("This item is not part of the Spartan Set");
        gui.printOnGameSide("It does not need to be equipped in order to get the set bonus for");
        gui.printOnGameSide("the spartan set.");
    }
}

