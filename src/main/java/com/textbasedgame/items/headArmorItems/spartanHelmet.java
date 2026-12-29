package com.textbasedgame.items.headArmorItems;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;

import com.textbasedgame.items.equipables;

import com.textbasedgame.items.chestArmorItems.spartanBreastplate;
import com.textbasedgame.items.footArmorItems.spartanBoots;
import com.textbasedgame.items.genericItems.headArmor;
import com.textbasedgame.items.legsArmorItems.spartanSkirt;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;

public class spartanHelmet extends headArmor {
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Heavy Armor", "Helmet", "Head Armor", "Bronze", "Strength", "Metal"));
    private static final Set<Class<? extends equipables>> setItems = new HashSet<>(Arrays.asList(spartanBoots.class, spartanHelmet.class, spartanBreastplate.class, spartanSkirt.class));
    public spartanHelmet(){
        armorAdd = (int)(getQualityEnum().getMultiplier() * 1.8);
        setPrice(25);
        setName("Spartan Helmet");
        equipmentSetName = "Spartan Set";
        buffs.add(new pair<>(buffTypes.STRENGTH, 1));
        setDescription("A bronze helmet with a bright red and black headress. You feel power course through you as you place the helmet on your head. After a look in the mirror you decide you look fairly intimidating, but you could be so much stronger if you found the rest of ancient greek set.");
    }
    public spartanHelmet(Quality qual){
        setQuality(qual);
        armorAdd = (int)(getQualityEnum().getMultiplier() * 1.8);
        equipmentSetName = "Spartan Set";
        setPrice(25);
        setName("Spartan Helmet");
        buffs.add(new pair<>(buffTypes.STRENGTH, 1));
        setDescription("A bronze helmet with a bright red and black headress. You feel power course through you as you place the helmet on your head. After a look in the mirror you decide you look fairly intimidating, but you could be so much stronger if you found the rest of ancient greek set.");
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
