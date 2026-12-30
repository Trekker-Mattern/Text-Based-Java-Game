package com.textbasedgame.playerFiles;

import com.textbasedgame.items.equipables;
import java.util.Set;
import java.util.ArrayList;
import com.textbasedgame.util.triple;
import com.textbasedgame.util.pair;
import com.textbasedgame.items.genericItems.holdables;
import com.textbasedgame.GUI.gui;

/**
 * PlayerBuffs
 */
public class PlayerBuffs {

    public static boolean isBuff = false;
    public enum buffTypes {STRENGTH, AGILITY, INTELLIGENCE, ARMOR, HEALTH_REGENERATION};
	
    public static ArrayList<triple<buffTypes, Integer, Integer>> buffs = new ArrayList<>();
    public static ArrayList<triple<buffTypes, Integer, Integer>> combatBuffs = new ArrayList<>();


    /////////////////////////////
    /// Returns the pair with buffType and Integer if there is a buff; if not returns null;
    /// /////////////////////////
    public static pair<buffTypes, Integer> getArmorSetBuff(){

        // For every item that is equipped, get the class names for the set, check all equipped items for the class (anyMatch) if all are there return the buff from the set
        for(equipables e : player.equippedItems){
            if(e instanceof holdables || e == null){
                continue;
            }

            Set<Class<? extends equipables>> setItems = e.getSetItems();
            if(setItems.isEmpty()){
                continue;
            }

            if(setItems.stream().allMatch(reqItem -> player.equippedItems.stream().anyMatch(eq -> eq.getClass() == reqItem))){
                return e.getSetBuff();
            }
        }
        return null;
    }


    public static void updateBuffs(){

        for(int i = 0; i < buffs.size(); i++){
            
            if(buffs.get(i).first == buffTypes.HEALTH_REGENERATION){
                player.health += buffs.get(i).second;
            }

            buffs.get(i).third--;
            if(buffs.get(i).third <= 0){
                gui.printOnGameSide("Your " + buffs.get(i).first + " buff with strength " + buffs.get(i).second + " has run out");
                buffs.remove(i);
                i--;
            }
        }
        if(buffs.isEmpty()){
            isBuff = false;
        }
    }
    public static void applyBuff(buffTypes bType, int bAmount, int bLength){

        buffs.add(new triple<>(bType, bAmount, bLength));

        if(isBuff == false){
            isBuff = true;
        }
        gui.updatePlayerSide();
    }

	public static void applyBuff(ArrayList<triple<buffTypes, Integer, Integer>> buffArray, buffTypes bType, int bAmount, int bLength){
	
        buffArray.add(new triple<>(bType, bAmount, bLength));

        if(isBuff == false){
            isBuff = true;
        }
        gui.updatePlayerSide();	
	}
	
	public static void clearCombatBuffs(){
		combatBuffs.clear();
	}

	public void updateBuffs(ArrayList<triple<buffTypes, Integer, Integer>> combatBuffs){
		if (combatBuffs.isEmpty()) return;

        for(int i = 0; i < combatBuffs.size(); i++){
            
            if(combatBuffs.get(i).first == buffTypes.HEALTH_REGENERATION){
                player.health += combatBuffs.get(i).second;
            }

            combatBuffs.get(i).third--;
            if(combatBuffs.get(i).third <= 0){
                gui.printOnGameSide("Your " + combatBuffs.get(i).first + " buff with strength " + combatBuffs.get(i).second + " has run out");
                combatBuffs.remove(i);
                i--;
            }
        }
        if(combatBuffs.isEmpty() && buffs.isEmpty()){
            isBuff = false;
        }

	}

	public static int getValueFromBuffs(buffTypes bufftype, ArrayList<triple<buffTypes, Integer, Integer>> buffList){
		int val = 0;
		for(triple<PlayerBuffs.buffTypes, Integer, Integer> b : buffList){
            if(b.first == bufftype){
                val += b.second;
            }
        }
		return val;
	}
}
