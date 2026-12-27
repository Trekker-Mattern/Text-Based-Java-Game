package com.textbasedgame.items.legsArmorItems;

import java.util.Set;


import com.textbasedgame.items.genericItems.legsArmor;

import java.util.HashSet;
import java.util.Arrays;

public class leatherPants extends legsArmor {
    private static final Set<String> tags = new HashSet<>(Arrays.asList("Light Armor", "Pants", "Legs Armor", "Leather"));
    public leatherPants(){
        armorAdd = (int)(getQualityEnum().getMultiplier() * 1.275);
        setPrice(13);
        setName("Leather Pants");
        setDescription("Some truly disgusting looking pants. Thick enough only to ward off the weakest attacks. Certainly better than nothing though.");
    }
    public leatherPants(Quality qual){
        setQuality(qual);
        armorAdd = (int)(getQualityEnum().getMultiplier() * 1.275);
        setPrice(13);
        setName("Leather Pants");
        setDescription("Some truly disgusting looking pants. Thick enough only to ward off the weakest attacks. Certainly better than nothing though.");
    }

    @Override
    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public void printInfo() {}
}
