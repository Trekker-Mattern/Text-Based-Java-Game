package com.textbasedgame.playerFiles;

import java.util.ArrayList;

import com.textbasedgame.Moves.Move;
import com.textbasedgame.items.genericItems.holdables;
import com.textbasedgame.monsters.monster;
import com.textbasedgame.util.TrekkerMath;
import com.textbasedgame.GUI.gui;

public class Combat {
    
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
        double diff = (m.getLevel() - player.playerLevel) + 0.5 * (m.getSpeed() - player.agility);  // This value determines the difference in ability between monster and player.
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

        /// If a monster misses, reduces damage
        monsterDamage = (int)(m.getStrength() * monsterMultiplyer);

        /// After armor damage on player
        monsterDamage =(int)(monsterDamage / ((((double)player.getArmor() + 10) / 10)  * 1.25));
        if(monsterDamage <= 0){monsterDamage = 0;}
        if(monsterDamage >= player.health){
            player.death(m, monsterDamage);
            player.dead = true;
            return 0;
        }
        gui.printOnGameSide(m.getName() + " " + m.attackString() + " for " + monsterDamage);
        m.attackEffects(monsterDamage);
        gui.updatePlayerSide();
        return monsterDamage;
    }

    /**
     * Calculates the damage done by the player to the monster
     * @param selectedMove The move selected by the player to attack the monster
     * @return True Miss Returns -1
     * @return int damage done by the player to the monster
     */
    public static int damageDone(Move selectedMove){
        
        double multiplier = performAccuracyCheck();
        if(multiplier == -1){return -1;} // Accounting for true miss

        if(player.LHand !=null && player.LHand.getMoveList().contains(selectedMove)){
            return (int)(getDMGCalcForWeapon(player.LHand) * multiplier * selectedMove.getBasePower()/100);
        }
        else if(player.RHand != null && player.RHand.getMoveList().contains(selectedMove)){
            return (int)(getDMGCalcForWeapon(player.RHand) * multiplier * selectedMove.getBasePower()/100);
        }
        else{
            return Math.max(1, (int)((player.getStrength() * multiplier)/2));
        }
    }

    /**
     * Performs an accuracy check to determine if the player's attack hits, misses, or crits.
     * The accuracy check is based on the player's level, agility, and intelligence.
     * @return -1 if the player misses, otherwise returns a multiplier for damage calculation.
     * @return double multiplier for damage calculation
     */
    private static double performAccuracyCheck(){
        double multiplier;
        boolean playerMiss = false;
        boolean playerCrit = false;
        
        double missValCheck = TrekkerMath.randomDouble(player.playerLevel, Math.clamp(player.getAgility()*2, 0, player.playerLevel));
        
        if(missValCheck < player.playerLevel/8){
            multiplier = 0;
            playerMiss = true;
        }
        else if(missValCheck < player.playerLevel/4){
            playerMiss = true;
            multiplier = TrekkerMath.randomDouble(.9, .2);
        }
        else if( player.getIntelligence() != 0 && TrekkerMath.randomInt(player.playerLevel, (player.playerLevel / player.getIntelligence())) > player.playerLevel*.8){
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
        return multiplier;
    }

    /**
     * Calculates the damage done by the player based on the weapon's damage type and the player's stats
     * @param h The weapon being used
     * @return int damage done by the weapon
     */
    private static int getDMGCalcForWeapon(holdables h){
        switch(h.getDMGType()){
            case INTELLIGENCE:
                return h.getItemDamage() + player.getIntelligence();
            case STRENGTH:
                return h.getItemDamage() + player.getStrength();
            case AGILITY:
                return h.getItemDamage() + player.getAgility();
            default:
                return player.getStrength();
        }
    }

    public static void onPlayerHit(monster m){
        if(player.LHand != null){player.LHand.attackEffects(m);}
        if(player.RHand != null){player.RHand.attackEffects(m);}
        
    }

    public static ArrayList<Move> getMoveset(){
        ArrayList<Move> moveset = new ArrayList<>();
        if(player.LHand != null){
            moveset.addAll(player.LHand.getMoveList());
        }
        if(player.RHand != null){
            moveset.addAll(player.RHand.getMoveList());
        }
        return moveset;
    }




}
