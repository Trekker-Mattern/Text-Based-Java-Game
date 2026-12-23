package com.textbasedgame.world.rooms;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.GUI.pictureLoader.imageIDs;
import com.textbasedgame.items.genericItems.attackingConsumable;
import com.textbasedgame.monsters.*;
import com.textbasedgame.world.world;
import com.textbasedgame.playerFiles.player;
import com.textbasedgame.util.itemInfoPrinter;
import com.textbasedgame.util.response;
import com.textbasedgame.util.selectionMenu;


public class baseMonsterRoom extends Room{
    private static final imageIDs roomID = imageIDs.CAVE;
    private monster m;

    public baseMonsterRoom(){
        m = monsterCreator.createMonster();
    }

    @Override
    public void openRoom() {
        super.openRoom();
        gui.pushOldText();
        monsterMenu(m);
    }

    public monster getMonster(){
        return m;
    };

    @Override
    public imageIDs getRoomID() {
        return roomID;
    }

    public static void monsterMenu(monster m){
        while(m.getHealth() > 0){
            gui.newlOnGameSide();
            m.printMonster();
            gui.printOnGameSide("What would you like to do?");
            gui.printOnGameSide("Fight, Use an item, Run, or Quit");
            String h = gui.getInput(); 
            gui.pushOldText();

            if(response.quit(h)){gui.quit();}
            if(response.respondRun(h)){world.run(); break;}
            if(h.equals("info")){itemInfoPrinter.infoMenu(); break;}

            //Fight the monster
            if(response.respondFight(h)){
                player.fightMonster(m);
                if(player.dead){
                    gui.printOnGameSide("You collapse to the floor and feel your spirit float away");
                    gui.printOnGameSide("--Press enter or type yes to continue your journey--");
                    if(response.respondNo(gui.getInput())){
                        gui.quit();
                    }
                    player.onRespawn();
                    return;
                }
                if(m.getHealth() <= 0){
                    gui.newlOnGameSide();
                    gui.printOnGameSide("You defeated " + m.getName() + "!");
                    int coinGain = (int)((player.luck * m.getLevel() / 4) + 1);
                    int xpGain = (int)((player.luck * m.getLevel())*2);
                    gui.printOnGameSide("You obtained " + coinGain + " shmeckles and " + xpGain + " XP!");
                    player.gold += coinGain;
                    player.gainXP(xpGain);
                    m.onMonsterDeath();
                    
                }
            }
            //////////////////////////////////////////
            //Use an item during a fight
            /////////////////////////////////////////
            else if(response.Items(h)){
                itemMenu(m);
            }
        }
    }


    private static void itemMenu(monster m){
        player.printPlayerItems();
        String userInput = gui.getInput("Which item would you like to use?");
        int itemIndex = selectionMenu.selectScreenToInteger(player.inventory, userInput);
        if(itemIndex == -1){
            if(userInput.toLowerCase().contains("info") ||userInput.toLowerCase().contains("help")){
                itemInfoPrinter.infoMenu();
                return;
            }
            gui.printOnGameSide("You did not select a valid item.");
            return;
        }

        
        if(player.inventory.get(itemIndex) instanceof attackingConsumable && m != null){
            attackingConsumable atkCons = (attackingConsumable)player.inventory.get(itemIndex);
            gui.printOnGameSide(atkCons.getAttackString());
            gui.printOnGameSide("You deal " + Integer.toString(((attackingConsumable)player.inventory.get(itemIndex)).getDamageInt()) + " to " + m.getName());
            m.subtractHealth(((attackingConsumable)player.inventory.get(itemIndex)).getDamageInt());

            if(m.getHealth() <= 0){
                gui.newlOnGameSide();
                gui.printOnGameSide("You defeated " + m.getName() + "!");
                int coinGain = (int)((player.luck * m.getLevel()) + 4);
                int xpGain = (int)((player.luck * m.getLevel())*4);
                gui.printOnGameSide("You obtained " + coinGain + " shmeckles and " + xpGain + " XP!");
                player.gold += coinGain;
                player.gainXP(xpGain);
                m.onMonsterDeath();
                
            }
            else{
                if(player.getAgility() < m.getSpeed()){
                    m.printMonster();
                    gui.printOnGameSide("While you use your item the monster attacks");
                    player.health -= player.damageTaken(m);
                }
            }
        }
        else{
            gui.printOnGameSide("You cannot use that item in combat!");
        }
        player.inventory.get(itemIndex).Use(); 
    }

}
