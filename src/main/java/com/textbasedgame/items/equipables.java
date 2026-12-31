package com.textbasedgame.items;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.playerFiles.player;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;
import com.textbasedgame.util.TrekkerMath;


public abstract class equipables extends item {
    protected boolean equipped = false;

    @Deprecated
    protected String qualityString;

    @Deprecated
    protected int quality;

    public ArrayList<pair<buffTypes, Integer>> buffs;
    protected String equipmentSetName;
    protected Quality qualityEnum;

    public enum Quality{
        BAD(0.65), MEDIOCRE(0.75), FINE(1.0), GOOD(1.1), EXCELLENT(1.25), PERFECT(1.375);

        private final double multiplier;
        Quality(double multiplier) {
            this.multiplier = multiplier;
        }
        public double getMultiplier() {
            return multiplier;
        }
        public String toString() {
            return Character.toUpperCase(this.name().charAt(0)) + this.name().toLowerCase().substring(1);
        }
    }    

    
    public equipables(){
        quality = (int)(TrekkerMath.randomInt(7,1));
        qualityEnum = Quality.values()[quality - 1];
        setQuality(qualityEnum);
        buffs = new ArrayList<>();
    }
    
    public pair<buffTypes,Integer> getSetBuff(){return new pair<>(null, null);}

    public final void setQuality(Quality qualityEnum){
        this.qualityEnum = qualityEnum;
        switch(qualityEnum){
            case BAD : qualityString = "Bad"; quality = 1; break;
            case MEDIOCRE : qualityString = "Mediocre"; quality = 2; break;
            case FINE : qualityString = "Fine"; quality = 3; break;
            case GOOD : qualityString = "Good"; quality = 4; break;
            case EXCELLENT : qualityString = "Excellent"; quality = 5; break;
            case PERFECT : qualityString = "Perfect"; quality = 6; break;
        }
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

    @Deprecated
    public String getQuality(){
        return qualityEnum.toString();
    }
    @Deprecated
    public int getQualityInt(){
        return qualityEnum.ordinal() + 1;
    }


    public Quality getQualityEnum(){
        return qualityEnum;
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

    public int getBuffValue(buffTypes buffType){
        for(pair<buffTypes, Integer> buff : buffs){
            if(buff.first.equals(buffType)){
                return buff.second;
            }
        }
        return 0;
    }
}
