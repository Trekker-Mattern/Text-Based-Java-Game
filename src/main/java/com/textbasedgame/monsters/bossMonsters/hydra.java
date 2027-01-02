package com.textbasedgame.monsters.bossMonsters;
import com.textbasedgame.GUI.gui;
import com.textbasedgame.items.*;
import com.textbasedgame.items.handItems.hydraHead;
import com.textbasedgame.monsters.boss;
import com.textbasedgame.monsters.monsterCreator;
import com.textbasedgame.playerFiles.*;
import com.textbasedgame.util.response;

public class hydra extends boss {
    public hydra(){
        setName("Hydra");
        setStrength(monsterCreator.strongMonsterStr(mLevel) + player.getIntelligence()/2);
        setOriginalHealth(monsterCreator.strongMonsterHealth(mLevel) + player.playerLevel);
        setSpeed(monsterCreator.slowMonsterSpeed(mLevel));
    }
    public void attackEffects(int damageDoneToPlayer){

        ///////////////////////
        /// FIX HYDRA BASED ON HAND --- Fixed
        /// /////////////////
            if((player.RHand != null && player.RHand.tagsContains("Sharp")) ||  (player.LHand != null && player.LHand.tagsContains("Sharp"))){
                gui.printOnGameSide("You chop off a head but it grows 2 more");
                this.maxHealth *= 2;
                mHealth *= 2;
                mStrength *= 2;
            }

    }
    @Override
    public String attackString() {
        return "bites you with one of its many heads";
    }

    @Override
    public void onMonsterDeath() {
        gui.printOnGameSide("The slain beast lies at your feet, the many heads still wiggling.");
        gui.printOnGameSide("You think they could be of use to you.");
        gui.printOnGameSide("Do you chop one off and take it with you?");
        if(response.respondYes(gui.getInput())){
            for(equipables e : player.equippedItems){
                if(e.tagsContains("Sharp") || e.tagsContains("Slicing")){
                    gui.printOnGameSide("You successfully remove a head from the beast and attach it to your belt");
                    player.addItemToPlayer(new hydraHead());
                    return;
                }
            }
            gui.printOnGameSide("You dont have anything to properly slice the head off so you leave the corpse.");
        }
    }

    @Override
    public void bossIntro(){
        gui.printOnGameSide("A dragon rests on the ground in front of you");
        gui.printOnGameSide("Its head rises up when you approach bearing its teeth");
        gui.printOnGameSide("A second head rises into sight");
        gui.printOnGameSide("Then a third and fourth appear");
        gui.printOnGameSide("You stare down the hydra which is now on its feet with its 6 heads at the ready");
    }
}
