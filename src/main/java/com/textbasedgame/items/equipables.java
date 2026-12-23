package com.textbasedgame.items;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.playerFiles.player;
import com.textbasedgame.playerFiles.player.buffTypes;
import com.textbasedgame.util.pair;
import com.textbasedgame.util.TrekkerMath;

public abstract class equipables extends item {
    protected boolean equipped = false;
    protected String qualityString;
    protected int quality;
    public ArrayList<pair<buffTypes, Integer>> buffs;
    protected String equipmentSetName;

    
    
    public equipables(){
        quality = (int)(TrekkerMath.randomInt(7,1));
        setQuality(quality);
        buffs = new ArrayList<>();
    }
    
    public pair<buffTypes,Integer> getSetBuff(){return new pair<>(null, null);}

    public final void setQuality(int x){
		assert(x > 0 && x < 7);
        quality = x;
        //1.bad 2.mediocre 3.fine 4.good 5.excellent 6.perfect
        switch(x){
            case 1 : qualityString = "Bad"; break;
            case 2 : qualityString = "Mediocre"; break;
            case 3 : qualityString = "Fine"; break;
            case 4 : qualityString = "Good"; break;
            case 5 : qualityString = "Excellent"; break;
            case 6 : qualityString = "Perfect"; break;
        }
    }
    public double getQualityMultiplier(){
        switch(quality){
            case 1 : return 0.65;
            case 2 : return 0.75;
            case 3 : return 1;
            case 4 : return 1.1;
            case 5 : return 1.25;
            case 6 : return 1.375;
        }
        return 1;
    }
    @Override
    public void Use(){
        if(!equipped){
            player.equippedItems.add(this);
            equipToSlot();
            onEquip();
            gui.printOnGameSide("You equipped " + this.getItemName());
            equipped = true;
        }
        else{
            player.equippedItems.remove(this);
            unequipFromSlot();
            onUnequip();
            gui.printOnGameSide("You unequipped " + this.getItemName());
            equipped = false;
        }
        gui.updatePlayerSide();

    }
    public void setEquipped(boolean setEq){
        equipped = setEq;
    }
    public String getQuality(){
        return qualityString;
    }
    public int getQualityInt(){
        return quality;
    }
    @Override
    public String toString(){
        if(isEquipped() == false){
            return getItemName() + " - " + getQuality();
        }
        return getItemName() + " - " + getQuality() + " - Equipped"; 
    }

    public void enchant(String enchantment){
        getTagsSet().add(enchantment);
    }

    public String getAttackString(){return "";}
    public String getEquipmentSetName(){return equipmentSetName;}
    public abstract void equipToSlot();
    protected void unequipFromSlot(){}
    public void onEquip(){}
    public void onUnequip(){}
    public int getArmorVal(){return 0;}
    public boolean isEquipped(){return equipped;}
    public boolean tagsContains(String tag){
        return getTagsSet().contains(tag);
    }
    public abstract String getEquipSlot();
    public Set<String> getItemTags(){
        return getTagsSet();
    }
    public ArrayList<pair<buffTypes, Integer>> getItemBuffs(){return buffs;}
    protected abstract Set<String> getTagsSet();
    public Set<Class<? extends equipables>> getSetItems(){return new HashSet<>();}
}
