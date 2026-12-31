package com.textbasedgame.items.headArmorItems;

import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;

import com.textbasedgame.items.equipables;

import com.textbasedgame.items.chestArmorItems.wizardCloak;
import com.textbasedgame.items.footArmorItems.wizardShoes;
import com.textbasedgame.items.genericItems.headArmor;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;

public class wizardHat extends headArmor {
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Light Armor", "Hat", "Head Armor", "Cloth", "Intelligence"));
    private static final Set<Class<? extends equipables>> setItems = new HashSet<>(Arrays.asList(wizardShoes.class, wizardHat.class, wizardCloak.class));

    public wizardHat(){
        armorAdd = (int)(getQualityEnum().getMultiplier() * 1.2);
        setPrice(25);
        setName("Wizard Hat");
        equipmentSetName = "Wizard Set";
        buffs.add(new pair<>(buffTypes.INTELLIGENCE, 1));
        setDescription("A silky and smooth pointy hat. Fairly unremarkable but renowned for its ability to channel magic through the wearer. Its powers could certainly be amplified with a full cloak and shoes.");
    }
    public wizardHat(Quality qual){
        setQuality(qual);
        armorAdd = (int)(getQualityEnum().getMultiplier() * 1.2);
        equipmentSetName = "Wizard Set";
        setPrice(25);
        setName("Wizard Hat");
        buffs.add(new pair<>(buffTypes.INTELLIGENCE, 1));
        setDescription("A silky and smooth pointy hat. Fairly unremarkable but renowned for its ability to channel magic through the wearer. Its powers could certainly be amplified with a full cloak and shoes.");
    } 
    @Override
    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public pair<buffTypes, Integer> getSetBuff() {
        return new pair<>(buffTypes.INTELLIGENCE, 5);
    }
    @Override
    public Set<Class<? extends equipables>> getSetItems() {
        return setItems;
    }
    @Override
    public void printInfo() {}
}
