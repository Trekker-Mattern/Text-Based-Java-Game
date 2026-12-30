package com.textbasedgame.monsters;
import java.util.Set;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.playerFiles.player;
import java.util.ArrayList;
import com.textbasedgame.util.triple;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.playerFiles.PlayerBuffs;


public class monster {

    //Subclasses for monster
    
    

    
    protected String mName;
    protected int mHealth;
    protected int mStrength;
    protected int mSpeed;
    protected int mArmour;
    protected int mLevel;
    protected int maxHealth;
	protected ArrayList<triple<buffTypes, Integer, Integer>> combatBuffs;



    /* 
    private static String[] fastMonsters = {"Goblin", "Snake", "Witch", "Vampire", "Banshee", "Kelpie", "Chupacabra", "Jersey Devil", "Kitsune", "Selkie", "Jackalope", "Qilin"};
    private static String[] armouredMonsters = {"Goblin", "Agressive Walrus", "Orc", "Troll", "Dragon", "Basilisk", "Boggart", "Naga", "Hodag"};
    private static String[] areaMonsterArray = {"Goblin", "Slime", "Agressive Walrus", "Dinosaur", "Snake", "Skeleton", "Orc", "Troll", "Witch", "Zombie", "Demon", "Dragon", "Vampire", "Werewolf", "Chimera", "Banshee", "Kelpie", "Dullahan", "Chupacabra", "Wendigo", "Jersey Devil", "Kitsune", "Nuckelavee", "Basilisk", "Fomorian", "Boggart", "Manticore", "Selkie", "Naga", "Bunyip", "Hodag", "Leshy", "Jackalope", "Qilin"};
    */
    
    public monster(){
		combatBuffs = new ArrayList<>();
        mLevel = monsterCreator.createMonsterLevel();
        mArmour = 0;
    }
    public void setName(String name){
        mName = name;
    }
    public String getName(){
        return mName;
    }
    public void setOriginalHealth(int hVal){
        maxHealth = hVal;
        mHealth = hVal;
    }
    public int getHealth(){
        return mHealth;
    }
    public int getMaxHealth(){
        return maxHealth;
    }
    public void setHealth(int x){
        mHealth = x;
    }
    private int getDamageAfterWeaknessCheck(int originalDmg){
        Set<String> weaknesses = getMonsterWeakness();
        if(weaknesses == null){return originalDmg;}
        int weaknessCount = 0;
        if(player.LHand != null){
            for(String weaponAttribute : player.LHand.getItemTags()){
                if(weaknesses.contains(weaponAttribute)){
                    gui.printOnGameSide("Your " + weaponAttribute + " weapon is strong against this monster!");
                    weaknessCount++;
                }
            }
        }
        if(player.RHand != null){
            for(String weaponAttribute : player.RHand.getItemTags()){
                if(weaknesses.contains(weaponAttribute)){
                    gui.printOnGameSide("Your " + weaponAttribute + " weapon is strong against this monster!");
                    weaknessCount++;
                }
            }
        }
        if(weaknessCount == 0){return originalDmg;}
        if(weaknessCount > 2){
            return originalDmg * weaknessCount;
        }
        else{
            return (int)(originalDmg * 1.4 * weaknessCount);
        }
    }
    public int subtractHealth(int x){

        int damageTaken = getDamageAfterWeaknessCheck(x);

        if(mArmour != 0){
            double armMultiplyer = 1.0 / mArmour;
            double subtractor = ((double)damageTaken * armMultiplyer);
            mHealth -= (int)subtractor;
            return (int)subtractor;
        }
        else{
            mHealth -= damageTaken;
            return damageTaken;
        }
    }
    public void setArmour(int armour){
        mArmour = armour;
    }
    public void setStrength(int strength){
        mStrength = strength + player.playerLevel;
    }
    public int getStrength(){
        return mStrength + PlayerBuffs.getValueFromBuffs(buffTypes.STRENGTH, combatBuffs);
    }
    public int getSpeed(){
        return mSpeed + PlayerBuffs.getValueFromBuffs(buffTypes.AGILITY, combatBuffs);
    }
    public void setSpeed(int speed){
        mSpeed = speed;
    }
    public int getLevel(){
        return mLevel;
    }
    public int getArmour(){
        return mArmour + PlayerBuffs.getValueFromBuffs(buffTypes.ARMOR, combatBuffs);
    }
    public String attackString(){
        return "slashes you for";
    }
    public void attackEffects(int x){}
    public void onMonsterDeath(){return;}
    public Set<String> getMonsterWeakness(){return null;}

    public void printMonster(){
        gui.setMonsterRoomUI(mName, mHealth, maxHealth);
        gui.printOnGameSide(mName + " level " + mLevel + " has " + mHealth + " HP.");
        if(player.getName().equals("debug")){
            gui.printOnGameSide(mName);
            gui.printOnGameSide("Stren" + mStrength);
            gui.printOnGameSide("Speed"+ mSpeed);
            gui.printOnGameSide("Armour"+ mArmour);
            gui.printOnGameSide("Health"+ mHealth);
            gui.printOnGameSide("Level"+ mLevel);
        }
    }
	public void updateBuffs(ArrayList<triple<buffTypes, Integer, Integer>> combatBuffs){
		if (combatBuffs.isEmpty()) return;

        for(int i = 0; i < combatBuffs.size(); i++){
            
            if(combatBuffs.get(i).first == buffTypes.HEALTH_REGENERATION){
                this.mHealth += combatBuffs.get(i).second;
            }

            combatBuffs.get(i).third--;
            if(combatBuffs.get(i).third <= 0){
                gui.printOnGameSide("Your " + combatBuffs.get(i).first + " buff with strength " + combatBuffs.get(i).second + " has run out");
                combatBuffs.remove(i);
                i--;
            }
        }
	}

}
