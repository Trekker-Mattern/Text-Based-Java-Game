package com.textbasedgame.world.rooms;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.GUI.pictureLoader.imageIDs;
import com.textbasedgame.GUI.GUISegments.TextPanel;
import com.textbasedgame.Moves.Move;
import com.textbasedgame.items.genericItems.attackingConsumable;
import com.textbasedgame.monsters.monster;
import com.textbasedgame.monsters.monsterCreator;
import com.textbasedgame.playerFiles.Combat;
import com.textbasedgame.playerFiles.PlayerBuffs;
import com.textbasedgame.playerFiles.player;
import com.textbasedgame.util.itemInfoPrinter;
import com.textbasedgame.util.response;
import com.textbasedgame.util.selectionMenu;
import com.textbasedgame.world.world;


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

    /**
     * Handles the monster menu in combat
     * @param m - The monster that the player is fighting
     * @return void
     */
    public static void monsterMenu(monster m){
        m.printMonster();
        while(m.getHealth() > 0){
            gui.newlOnGameSide();
            gui.printOnGameSide("What would you like to do?");
            gui.printOnGameSide("Fight, Use an item, Run, or Quit");
            String h = gui.getInput(); 
            gui.newlOnGameSide();

            if(response.quit(h)){gui.quit();}
            if(response.respondRun(h)){world.run(); break;}
            if(h.equals("info")){itemInfoPrinter.infoMenu(); break;}

            //Fight the monster
            if(response.respondFight(h)){
                fightMonster(m);
                if(player.dead){
                    gui.textPanel.removeAll();
                    PlayerBuffs.clearCombatBuffs();
                    player.onRespawn();
                    return;
                }
                if(m.getHealth() > 0){ gui.updateMonsterRoomUI(m.getHealth(), m.getMaxHealth()); }
            }
            //////////////////////////////////////////
            //Use an item during a fight
            /////////////////////////////////////////
            else if(response.Items(h)){
                itemMenu(m);
            }
            else{continue;}
            
        }
		PlayerBuffs.clearCombatBuffs();
        gui.pushOldText();
    }

    /**
     * Performs the fight between the player and the monster.
     * Damage is calculated based on the player's selected move, stats, and the monster's stats.
     * The player attacks first if they are faster than the monster, otherwise the monster attacks first.
     * If either dies, the other does not attack.
     * @param m
     */
    private static void fightMonster(monster m){

        Move selectedMove = gui.getInput(Combat.getMoveset());

        int dmgToMonster = Combat.damageDone(selectedMove);
        int dmgToPlayer = Combat.damageTaken(m);

        if(dmgToMonster == -1){dmgToMonster = 0;}
        if(dmgToPlayer == -1){dmgToPlayer = 0;}

        applyDamage(dmgToMonster, dmgToPlayer, m);

        if(player.dead){
            gui.printOnGameSide("You collapse to the floor and feel your spirit float away");
            gui.printOnGameSide("--Press enter or type yes to continue your journey--");
            if(response.respondNo(gui.getInput())){
                gui.quit();
            }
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

    /**
     * Applies the damage to the monster and player based on their speed and agility. 
     * If the monster is faster than the player, it attacks first. 
     * If the player is faster than the monster, they attack first.
     * If either dies the other does not attack.
     * @param dmgToMonster
     * @param dmgToPlayer
     * @param m
     */
    private static void applyDamage(int dmgToMonster, int dmgToPlayer, monster m){
        if(m.getSpeed() > player.agility){
            if(dmgToMonster == 0){ dmgToMonster = 1; }
            if(dmgToMonster == -1){ dmgToMonster = 0; } // Accounting for true miss

            Combat.onPlayerHit(m);
            player.health -= dmgToPlayer;
            if(player.dead) return;
            dmgToMonster = m.subtractHealth(dmgToMonster);
            gui.printOnGameSide("You " + player.getPlayerAttackString()+ " " + m.getName() + " for "+ dmgToMonster);
        }
        else{
            if(dmgToMonster == 0){ dmgToMonster = 1; }
            if(dmgToMonster == -1){ dmgToMonster = 0; } // Accounting for true miss
            dmgToMonster = m.subtractHealth(dmgToMonster);
            gui.printOnGameSide("You " + player.getPlayerAttackString()+ " " + m.getName() + " for "+ dmgToMonster);
            if(m.getHealth() > 0) {
                Combat.onPlayerHit(m);
                player.health -= dmgToPlayer;
                if(player.dead) return;
            }
        }
        if(m.getHealth() > 0){
            gui.printOnGameSide(m.getName() + " has " + m.getHealth() + " health left");
        }
        gui.newlOnGameSide();
        gui.updatePlayerSide();
        
    }


    /**
     * Handles the item menu in combat
     * @param m - The monster that the player is fighting, used if the player uses an attacking consumable item or checking speed
     * @return void
     */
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
                    player.health -= Combat.damageTaken(m);
                }
            }
        }
        else{
            gui.printOnGameSide("You cannot use that item in combat!");
        }
        player.inventory.get(itemIndex).Use(); 
    }

}
