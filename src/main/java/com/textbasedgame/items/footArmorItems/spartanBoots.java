package com.textbasedgame.items.footArmorItems;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.textbasedgame.items.chestArmorItems.spartanBreastplate;
import com.textbasedgame.items.equipables;
import com.textbasedgame.items.genericItems.boots;
import com.textbasedgame.items.headArmorItems.spartanHelmet;

import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;

public class spartanBoots extends boots {
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Heavy Armor", "Boots", "Shoes" ,"Legs Armor", "Bronze", "Strength", "Metal"));
    private static final Set<Class<? extends equipables>> setItems = new HashSet<>(Arrays.asList(spartanBoots.class, spartanHelmet.class, spartanBreastplate.class));
    public spartanBoots(){
        armorAdd = (int)(getQualityEnum().getMultiplier() * 0.8);
        setPrice(12);
        setName("Sandals");
        equipmentSetName = "Spartan Set";
        buffs.add(new pair<>(buffTypes.STRENGTH, 1));
        setDescription("How the ancient greeks wore these shoes may forever be a mystery to you. They seem to provide very little in terms of protection, but you seem to feel a sense of power that could definately be amplified by wearing a full set of Spartan Armor");
    }
    public spartanBoots(Quality qual){
        setQuality(qual);
        armorAdd = (int)(getQualityEnum().getMultiplier() * 0.8);
        setPrice(12);
        setName("Sandals");
        buffs.add(new pair<>(buffTypes.STRENGTH, 1));
        setDescription("How the ancient greeks wore these shoes may forever be a mystery to you. They seem to provide very little in terms of protection, but you seem to feel a sense of power that could definately be amplified by wearing a full set of Spartan Armor");
    } 
    @Override
    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public pair<buffTypes, Integer> getSetBuff() {
        return new pair<>(buffTypes.STRENGTH, 5);
    }
    @Override
    public Set<Class<? extends equipables>> getSetItems() {
        return setItems;
    }
    @Override
    public void printInfo() {}
}
