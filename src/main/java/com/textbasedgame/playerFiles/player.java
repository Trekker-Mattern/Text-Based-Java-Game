package com.textbasedgame.playerFiles;
import java.util.ArrayList;
import java.util.Set;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.items.consumables;
import com.textbasedgame.items.equipables;
import com.textbasedgame.items.genericItems.boots;
import com.textbasedgame.items.genericItems.chestArmor;
import com.textbasedgame.items.genericItems.headArmor;
import com.textbasedgame.items.genericItems.holdables;
import com.textbasedgame.items.genericItems.holdables.damageTypes;
import com.textbasedgame.items.genericItems.keyItem;
import com.textbasedgame.items.genericItems.legsArmor;
import com.textbasedgame.items.item;
import com.textbasedgame.monsters.monster;
import com.textbasedgame.util.TrekkerMath;
import com.textbasedgame.util.pair;
import com.textbasedgame.util.response;
import com.textbasedgame.util.saveFiles;
import com.textbasedgame.util.triple;
import com.textbasedgame.world.world;
import com.textbasedgame.world.roomFactory;


// Singleton class: accessed statically throughout game
public abstract class player {

    public enum buffTypes {STRENGTH, AGILITY, INTELLIGENCE, ARMOR, HEALTH_REGENERATION};

    //Overall inventory
    public static ArrayList<item> inventory = new ArrayList<>();

    //Keeping track of equipped items
    public static ArrayList<equipables> equippedItems = new ArrayList<>();
    // Key Item Inventory
    public static ArrayList<keyItem> keyItemInventory = new ArrayList<>();


    ///////////////////////
    /// Player inventory
    /// ///////////////////
    public static holdables LHand;
    public static holdables RHand;
    public static headArmor helm;
    public static chestArmor chestplate;
    public static legsArmor pants;
    public static boots shoes;



    public static String name;
    //private static String race;
    public static int strength;
    public static int agility;
    public static int intelligence;
    public static int armor = 0;
    public static double luck = TrekkerMath.randomDouble(4.0, 0.1);
    public static int gold = (int)(5 * luck);
    public static int playerLevel = 5;
    private static int maxHealth;
    public static int health;
    private static int xpToLevelUp = 10;
    private static int xp = 0;
    public static boolean isBuff = false;
    public static ArrayList<triple<buffTypes, Integer, Integer>> buffs = new ArrayList<>();
    public static boolean dead = false;

    private static final int totalMaxStartingSkills = 5;





    public static void update(){
        if(isBuff == true){
            updateBuffs();
        }
    }


    //Allocating Skill Points
    public static void allocateSkillPoints(int pStrength, int pAgility, int pIntelligence){
        strength = pStrength;
        agility = pAgility;
        intelligence = pIntelligence;
        maxHealth = (int)((double)(strength + 1) * (luck+1)) + 10;
        health = maxHealth;
    }
    public static void allocateSkillPoints(){
        strength = (int)(TrekkerMath.randomInt(totalMaxStartingSkills,0));
        maxHealth = (int)((double)(strength + 1) * (luck+1)) + 10;
        health = maxHealth;
        intelligence = (int)(TrekkerMath.randomInt(totalMaxStartingSkills - strength,0));
        agility = (totalMaxStartingSkills - (strength + intelligence));

    }
    
    //Print your stats
    public static void printStats(){
        gui.updatePlayerSide();
        gui.printOnGameSide("Health: "+ health + "/"+maxHealth); 
        gui.printOnGameSide("Strength: " + strength); 
        gui.printOnGameSide("Agility: " + agility); 
        gui.printOnGameSide("Intelligence: " + intelligence);
    }
    /**Using a buffstat enum return true if the stat is the highest stat of the three main stats**/
    public static boolean isMajorityStat(buffTypes stat){
        if(stat == buffTypes.STRENGTH){
            return (strength >= agility && strength >= intelligence);
        }
        else if(stat == buffTypes.AGILITY){
            return (agility >= strength && agility >= intelligence);
        }
        else if(stat == buffTypes.INTELLIGENCE){
            return (intelligence >= strength && intelligence >= agility);
        }
        return false;
    }
    
    //TODO: REFACTOR (use the enum as a variable for which thing to look for) 
    // BUFFS ARE (BUFFTYPE, BUFF STRENGTH, BUFF DURATION)
    // Strength Getter
    public static int getStrength(){
        int val = strength;
        for(triple<buffTypes, Integer, Integer> b : buffs){
            if(b.first == buffTypes.STRENGTH){
                val += b.second;
            }
        }

        for(equipables e : equippedItems){
            for(pair<buffTypes, Integer>buff : e.buffs){
                if(buff.first == buffTypes.STRENGTH){
                    val+= buff.second;
                }
            }
        }
        
        try{
            pair<buffTypes, Integer> buffPair = getArmorSetBuff();
            if(buffPair != null && buffPair.first != null && buffPair.first == buffTypes.STRENGTH){
                val += buffPair.second;
            }
            return val;
        }
        catch(Exception e){
            //If it fails to get the set buff then just return the armor value
            return val;
        }
    }

    //Agility Getter
    public static int getAgility(){
        int val = agility;
        for(triple<buffTypes, Integer, Integer> b : buffs){
            if(b.first == buffTypes.AGILITY){
                val += b.second;
            }
        }

        for(equipables e : equippedItems){

            for(pair<buffTypes, Integer>buff : e.buffs){
                if(buff.first == buffTypes.AGILITY){
                    val+= buff.second;
                }
            }
        }
        try{
            pair<buffTypes, Integer> buffPair = getArmorSetBuff();
            if(buffPair != null && buffPair.first != null && buffPair.first == buffTypes.AGILITY){
                val += buffPair.second;
            }
            return val;
        }
        catch(Exception e){
            //If it fails to get the set buff then just return the armor value
            return val;
        }
    }

    //Intelligence Getter
    public static int getIntelligence(){
        int val = intelligence;
        for(triple<buffTypes, Integer, Integer> b : buffs){
            if(b.first == buffTypes.INTELLIGENCE){
                val += b.second;
            }
        }

        for(equipables e : equippedItems){

            for(pair<buffTypes, Integer>buff : e.buffs){
                if(buff.first == buffTypes.INTELLIGENCE){
                    val+= buff.second;
                }
            }
        }
        try{
            pair<buffTypes, Integer> buffPair = getArmorSetBuff();
            if(buffPair != null && buffPair.first != null && buffPair.first == buffTypes.INTELLIGENCE){
                val += buffPair.second;
            }
            return val;
        }
        catch(Exception e){
            //If it fails to get the set buff then just return the armor value
            return val;
        }
    }

    public static int getArmor(){
        int val = armor;
        for(triple<buffTypes, Integer, Integer> b : buffs){
            if(b.first == buffTypes.ARMOR){
                val += b.second;
            }
        }

        for(equipables e : equippedItems){
            if(!(e instanceof holdables) && e != null){
                val += e.getArmorVal();
            }
        }
        for(equipables e : equippedItems){

            for(pair<buffTypes, Integer>buff : e.buffs){
                if(buff.first == buffTypes.ARMOR){
                    val+= buff.second;
                }
            }
        }

        try{
            pair<buffTypes, Integer> buffPair = getArmorSetBuff();
            if(buffPair != null && buffPair.first != null && buffPair.first == buffTypes.ARMOR){
                val += buffPair.second;
            }
            return val;
        }
        catch(Exception e){
            //If it fails to get the set buff then just return the armor value
            return val;
        }
    }


    //Getters and Setters!!
    public static int getMaxHealth(){
        return maxHealth;
    }
    public static void setMaxHealth(int x){
        maxHealth = x;
    }
    public static int getHealth(){
        return health;
    }
    public static void setHealth(int x){
        health = x;
    }
    public static void addHealth(int x){
        if(health + x < maxHealth)
            {health += x;}
        else{health = maxHealth;}
        gui.updatePlayerSide();
    }
    public static int getXpToLevelUp(){
        return xpToLevelUp;
    }
    public static void setXpToLevelUp(int x){
        xpToLevelUp = x;
    }
    public static int getXP(){
        return xp;
    }
    public static void setXP(int x){
        xp = x;
    }
    public int getgold(){
        return gold;
    }
    public static void setName(String name) {
        player.name = name;
    }
    public static String getName(){
        return name;
    }





    ///////////////////////////
    /// 
    /// ADD Items To Player!!
    /// 
    ///////////////////////////
    public static void addItemToPlayer(item i){
        if(i instanceof consumables){
            consumables cons = (consumables)i;
            for(item itm : inventory){
                if(itm instanceof consumables && cons.equals((consumables)itm)){
                    ((consumables)itm).increaseStackValue(cons.getStackValue());
                    return;
                }
            }
            inventory.add(i);
        }
        else{
            inventory.add(i);
        }
    }
    public static void addItemToPlayer(equipables i, boolean equipped){
        inventory.add(i);
        if(equipped){
            equippedItems.add(i);
            i.equipToSlot();
            i.onEquip();
            i.setEquipped(true);
        }
    }
    public static void removeItemFromPlayer(item itemToRemove){
        for(item i : inventory){
            if(itemToRemove.equals(i)){
                if(i instanceof equipables && ((equipables)i).isEquipped()){
                    ((equipables)i).Use();
                }
                inventory.remove(i);
                return;
            }
        }
    }


    public static void addKeyItemToPlayer(keyItem itm){
        keyItemInventory.add(itm);
    }

    public static void askWhichHandToEquipTo(holdables itemToSwap){
        
        gui.printOnGameSide("Which hand would you like to switch?");
        String handToPick = gui.getInput();
        if(response.Left(handToPick)){
            LHand.Use();
            LHand = itemToSwap;
        }
        else{
            RHand.Use();
            RHand = itemToSwap;
        }
        gui.updatePlayerSide();

    }

    public static void printPlayerItems(){
        int printingNum = 1;
        for(item e : inventory){
            String s;
            if(e instanceof consumables && ((consumables)e).getStackValue() > 1){
                s = printingNum + ": " + ((consumables)e).inventoryPrintingString();
            }
            else{
                s = printingNum + ": " + e.toString();
            }
            gui.printOnGameSide(s);
            printingNum++;
        }
    }

    public static void printKeyItems(){
        for(int i = 0; i < keyItemInventory.size(); i++){
            gui.printOnGameSide(" " + keyItemInventory.get(i).toString());
        }
    }


    /////////////////////////////
    /// Returns the pair with buffType and Integer if there is a buff; if not returns null;
    /// /////////////////////////
    public static pair<buffTypes, Integer> getArmorSetBuff(){

        // For every item that is equipped, get the class names for the set, check all equipped items for the class (anyMatch) if all are there return the buff from the set
        for(equipables e : equippedItems){
            if(e instanceof holdables || e == null){
                continue;
            }

            Set<Class<? extends equipables>> setItems = e.getSetItems();
            if(setItems.isEmpty()){
                continue;
            }

            if(setItems.stream().allMatch(reqItem -> equippedItems.stream().anyMatch(eq -> eq.getClass() == reqItem))){
                return e.getSetBuff();
            }
        }
        return null;
    }


    //////////////////////////
    /// 
    /// Buffs
    /// 
    //////////////////////////
    
    public static void updateBuffs(){

        for(int i = 0; i < buffs.size(); i++){
            
            if(buffs.get(i).first == buffTypes.HEALTH_REGENERATION){
                health += buffs.get(i).second;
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


	/**
	 * Long function for allocating skill points
     * Only should run once at the start of the game
	 */
    public static void playerPointAllocation(){

        int stpts = 0;
        int aglpts = 0;
        int intpts = 0;

        int totalpts = 0; //points spent
        while(totalpts < totalMaxStartingSkills){
            
            int ptsAllocated = getPointsToAllocate("strength", totalpts, totalMaxStartingSkills); 
            stpts += ptsAllocated;
            totalpts += ptsAllocated;
            
            ptsAllocated = getPointsToAllocate("agility", totalpts, totalMaxStartingSkills); 
            aglpts += ptsAllocated;
            totalpts += ptsAllocated;

            ptsAllocated = getPointsToAllocate("intelligence", totalpts, totalMaxStartingSkills); 
            intpts += ptsAllocated;
            totalpts += ptsAllocated;

            if(totalpts < totalMaxStartingSkills){
                while(true){
                    gui.printOnGameSide("\nYou have " + (totalMaxStartingSkills-totalpts) + " left to spend. \nWould you like to go back and add points to the attributes?");
                    String userResponse = gui.getInput();
                    if(response.respondYes(userResponse)){
                        break;
                    }
                    else if(response.respondNo(userResponse)){
                        allocateSkillPoints(stpts, aglpts, intpts);
                        gui.updatePlayerSide();
                        return;
                    }
                }
            }

        }
        
        allocateSkillPoints(stpts, aglpts, intpts);
        gui.updatePlayerSide();
    }

    private static int getPointsToAllocate(String attribute, int currentTotal, int totalMaxStartingSkills){
        gui.printOnGameSide("How many points would you like to allocate to " + attribute + "?");
        gui.printOnGameSide("You have " + (totalMaxStartingSkills-currentTotal) + " left to spend");
        int temp = response.parseInt(gui.getInput(), false, true);
        if(temp == -1){
            gui.printOnGameSide("That isnt a valid number... Back to elementary school with you!");
            return 0;
        }
        if(temp <= (totalMaxStartingSkills - currentTotal) && temp != -1){
            currentTotal += temp;
            gui.printOnGameSide("You allocate " + temp + " to " + attribute + "!");
        }
        else{
            gui.printOnGameSide("You silly goose you don't have " + temp + " points to spend you only have " + (totalMaxStartingSkills - currentTotal));
            return 0;
        }
        return temp;
    }




    


    ///////////////////////////////////////////////////
    // Fighting things
    ///////////////////////////////////////////////////
	



    public static String getPlayerAttackString(){
        if (RHand != null){
            return RHand.getAttackString();
        }
        else if(LHand != null){
            return LHand.getAttackString();
        }
        return "slap";
    }

    /**
     * Deal damage to monster and have player take damage from monster. Order based on speed. Also applies on hit effects.
     * @param m The monster to fight
     */
    public static void fightMonster(monster m){
        
        if(m.getSpeed() > agility){
            int damageDoneToMonster = damageDone();
            if(damageDoneToMonster == 0){ damageDoneToMonster = 1; }
            if(damageDoneToMonster == -1){ damageDoneToMonster = 0; } // Accounting for true miss

            onPlayerHit(m);
            health -= damageTaken(m);
            if(dead) return;
            damageDoneToMonster = m.subtractHealth(damageDoneToMonster);
            gui.printOnGameSide("You " + getPlayerAttackString()+ " " + m.getName() + " for "+ damageDoneToMonster);
        }
        else{
            int damageDoneToMonster = damageDone();
            if(damageDoneToMonster == 0){ damageDoneToMonster = 1; }
            if(damageDoneToMonster == -1){ damageDoneToMonster = 0; } // Accounting for true miss
            damageDoneToMonster = m.subtractHealth(damageDoneToMonster);
            gui.printOnGameSide("You " + getPlayerAttackString()+ " " + m.getName() + " for "+ damageDoneToMonster);
            if(m.getHealth() > 0) {
                onPlayerHit(m);
                health -= damageTaken(m);
                if(dead) return;
            }
        }
        if(m.getHealth() > 0){
            gui.printOnGameSide(m.getName() + " has " + m.getHealth() + " health left");
        }
        gui.newlOnGameSide();
        gui.updatePlayerSide();
        
    }

    /////////////////////////////
    ///  Damage!
    /// ////////////////////////

    /**
     * Calculates the damage to be taken by the player from a monster 
     * Does not apply damage to the player, just returns the damage to be taken
     * @param m The monster that is attacking the player
     * @return int damage to be taken by the player
     */
    public static int damageTaken(monster m){

        int monsterDamage;
        boolean monsterMiss;
        double monsterMultiplyer = 1;
        final double missExponential = 2.2;
        final double levelDifferenceMultiplier = 0.15;
        //Did monster miss
        double diff = (m.getLevel() - playerLevel) + 0.5 * (m.getSpeed() - agility);  // This value determines the difference in ability between monster and player.
        double hitChance = Math.max(0.001, 1 / (1 + Math.exp(-(missExponential + levelDifferenceMultiplier * diff))));
        if(TrekkerMath.randomDouble(1, 0) > hitChance){
            monsterMiss = true;
        }
        else{
            monsterMiss = false;
        }
        if(monsterMiss == true){
            monsterMultiplyer = 0;
            gui.printOnGameSide("The monster missed and you take 0 damage!");
            return 0;
        }

        /// This is to account for monster misses
        monsterDamage = (int)(m.getStrength() * monsterMultiplyer);

        /// After armor damage on player
        monsterDamage =(int)(monsterDamage / ((((double)getArmor() + 10) / 10)  * 1.25));

        if(monsterDamage >= health){
            death(m, monsterDamage);
            dead = true;
            return 0;
        }
        gui.printOnGameSide(m.getName() + " " + m.attackString() + " for " + monsterDamage);
        m.attackEffects(monsterDamage);
        gui.updatePlayerSide();
        return monsterDamage;
    }

    ///// TODO: Change how crits work
    /**
     * Calculates the damage done by the player to the monster
     * @return True Miss Returns -1
     * @return int damage done by the player to the monster
     */
    public static int damageDone(){
        double multiplier;
        boolean playerMiss = false;
        boolean playerCrit = false;
        
        double missValCheck = TrekkerMath.randomDouble(playerLevel, Math.clamp(getAgility()*2, 0, playerLevel));
        
        if(missValCheck < playerLevel/8){
            multiplier = 0;
            playerMiss = true;
        }
        else if(missValCheck < playerLevel/4){
            playerMiss = true;
            multiplier = TrekkerMath.randomDouble(.9, .2);
        }
        else if( getIntelligence() != 0 && TrekkerMath.randomInt(playerLevel, (playerLevel / getIntelligence())) > playerLevel*.8){
            multiplier = TrekkerMath.randomDouble(2, 1.3);
            playerCrit = true;
        }
        else {
            multiplier = 1;
        }

        //Print out the result of the accuracy 
        if(playerMiss == true){
            if(multiplier != 0){
                gui.printOnGameSide("You swing and only graze the monster but it still does damage.");
            }
            else{
                gui.printOnGameSide("You completely miss on your attack hitting nothing but air.");
                return -1;
            }
        }
        else if(playerCrit == true){
            String strMultiplier = String.format("%.2f", multiplier); 
            gui.printOnGameSide("You hit the monster on the weak spot dealing " + strMultiplier + " times damage");
        }
        

        ///////////////////////
        /// 
        /// New System for this this currently kind of sucks
        /// 
        /// ////////////////

        int LHandDMG;
        int RHandDMG;

        damageTypes LHandDMGType;
        damageTypes RHandDMGType;

        if(LHand == null){
            LHandDMGType = damageTypes.STRENGTH;
            LHandDMG = 0;
        }
        else{
            LHandDMGType = LHand.getDMGType();
            LHandDMG = getDMGCalcForWeapon(LHand);
        }

        if(RHand == null){
            RHandDMGType = damageTypes.STRENGTH;
            RHandDMG = 0;
        }
        else{
            RHandDMG = getDMGCalcForWeapon(RHand);
            RHandDMGType = RHand.getDMGType();
        }

        if(LHand == null && RHand == null){
            return (int)(getStrength() * multiplier);
        }


        if(LHandDMGType == RHandDMGType){
            int dmg = LHandDMG + RHandDMG;
            dmg *= 1.15;
            dmg *= multiplier;
            return dmg;
        }
        int dmg = LHandDMG + RHandDMG;
        dmg *= multiplier;
        return dmg;
    }

    private static int getDMGCalcForWeapon(holdables h){
        
        if(h.getDMGType() == damageTypes.INTELLIGENCE){
            return h.getItemDamage() + getIntelligence();
        }
        else if(h.getDMGType() == damageTypes.STRENGTH){
            return h.getItemDamage() + getStrength();
        }
        else if(h.getDMGType() == damageTypes.AGILITY){
            return h.getItemDamage() + getAgility();
        }
        else{
            return getStrength();
        }
    }

    public static void onPlayerHit(monster m){
        if(LHand != null){LHand.attackEffects(m);}
        if(RHand != null){RHand.attackEffects(m);}
        
    }


    //////////////////////
    /// Levels
    /// //////////////////
    private static void levelPrompt(){
        if(xp >= xpToLevelUp){
            gui.printOnGameSide("Which stat would you like to level up?");
            gui.printOnGameSide("Your options are, Strength, Agility, Intelligence, or Health");
            
            String temp = gui.getInput();
            try {
                int num = response.parseInt(temp, false, false);
                if(num == 1){temp = "strength";}
                else if(num == 2){temp = "agility";}
                else if(num == 3){temp = "intelligence";}
                else if(num == 4){temp = "health";}
                else{temp = "health";}
            } catch (NumberFormatException ex) {}
            if(temp.toLowerCase().contains("strength") || temp.toLowerCase().equals("s")){
                temp = "Strength";
                strength += 1;
            }
            else if(temp.toLowerCase().contains("agility") || temp.toLowerCase().equals("a")){
                temp = "Agility";
                agility += 1;
            }
            else if(temp.toLowerCase().contains("intelligence") || temp.toLowerCase().equals("i")){
                temp = "Intelligence";
                intelligence += 1;
            }
            else {
                maxHealth += 10;
                health += (int)(((double)health/maxHealth)*10);
                temp = "Health";
            }
            xp -= xpToLevelUp;
            xpToLevelUp *= 1.375;
            gui.printOnGameSide("You level up " + temp);
            gui.printOnGameSide("Your stats are now ");
            printStats();
            gui.updatePlayerSide();
        }
    }
    public static int getPlayerLevel(){
        return playerLevel;
    }
    public static void gainXP(int exp){
        xp += exp;
        while(xp >= xpToLevelUp){
            playerLevel++;
            levelPrompt();
        }
    }


    public static void death(monster m, int monsterDamage){
        dead = true;
        health = 0;
        gui.printOnGameSide("You have been killed by " + m.getName() + " after it " + m.attackString() + " for " + monsterDamage);
        gui.printOnGameSide("Here are your final stats");
        printPlayerItems();
        printStats();

        saveFiles.save();
    }
    public static void death(){
        dead = true;
        health = 0;
        gui.printOnGameSide("You have died...");
        gui.printOnGameSide("Here are your final stats");
        printPlayerItems();
        printStats();
        
        saveFiles.save();
    }

    public static void onRespawn(){
            dead = false;
            world.AREANUM =0;
            world.stageNum = -1;
            world.updateArea();
            roomFactory.regenerateRoomQueue();
            buffs.clear();
            gold = (int)(gold * 0.25);
            setHealth(getMaxHealth());


            agility = (int)(agility / 1.3);
            intelligence = (int)(intelligence / 1.3);
            strength = (int)(strength / 1.3);
            xpToLevelUp = Math.min(xpToLevelUp / 3, 2);
            xp = 0;
            
            gui.printOnGameSide("You awaken with a sudden rush back at the village, all your progress gone");
            gui.printOnGameSide("At least you kept your equipment...");
            gui.printOnGameSide("It took the doctor " + gold + " gold to shove your spirit back into your body");
            gui.printOnGameSide("Wow... you've got a pricy soul");
            gui.printOnGameSide("Your body is back, but it doesnt seem quite to be the same as before, you feel weaker...");

            gui.printOnGameSide("---- Enter Any Input to Continue ----");
            gui.updatePlayerSide();
            gui.getInput();
    }
}
