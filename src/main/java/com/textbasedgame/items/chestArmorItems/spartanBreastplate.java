package com.textbasedgame.items.chestArmorItems;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.textbasedgame.items.equipables;
import com.textbasedgame.items.footArmorItems.spartanBoots;
import com.textbasedgame.items.genericItems.chestArmor;
import com.textbasedgame.items.headArmorItems.spartanHelmet;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;

public class spartanBreastplate extends chestArmor {
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Heavy Armor", "Chestplate", "Legs Armor", "Bronze", "Strength", "Metal"));
    private static final Set<Class<? extends equipables>> setItems = new HashSet<>(Arrays.asList(spartanBoots.class, spartanHelmet.class, spartanBreastplate.class));
    public spartanBreastplate(){
        armorAdd = (int)(getQualityEnum().getMultiplier() * 2.0);
        setPrice(52);
        setName("Spartan Breastplate");
        equipmentSetName = "Spartan Set";
        buffs.add(new pair<>(buffTypes.STRENGTH, 1));
        setDescription("A bronze chestplate that was worn originally by ancient greek soldiers. Though the metal seems outdated by current standards, there seems to be some deeper power that can be gained through wearing a full set of this armor.");
    }
    public spartanBreastplate(Quality qual){
        setQuality(qual);
        armorAdd = (int)(getQualityEnum().getMultiplier() * 2.0);
        setPrice(52);
        setName("Spartan Breastplate");
        equipmentSetName = "Spartan Set";
        buffs.add(new pair<>(buffTypes.STRENGTH, 1));
        setDescription("A bronze chestplate that was worn originally by ancient greek soldiers. Though the metal seems outdated by current standards, there seems to be some deeper power that can be gained through wearing a full set of this armor.");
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
