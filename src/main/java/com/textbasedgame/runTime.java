package com.textbasedgame;
import java.io.File;
import java.util.Random;

import com.textbasedgame.GUI.TitleScreen.TitleScreen;
import com.textbasedgame.GUI.gui;
import com.textbasedgame.GUI.pictureLoader.imageIDs;
import com.textbasedgame.items.consumableItems.throwingKnife;
import com.textbasedgame.items.handItems.club;
import com.textbasedgame.items.handItems.dagger;
import com.textbasedgame.items.handItems.wand;
import com.textbasedgame.items.equipables.Quality;
import com.textbasedgame.monsters.*;
import com.textbasedgame.playerFiles.*;
import com.textbasedgame.util.response;
import com.textbasedgame.util.saveFiles;
import com.textbasedgame.world.*;


public class runTime
{
    public static String SAVE_FILE_ROOT;
    private static boolean newSaveFolderBool;
    
    public static void main(String[] args) {
       
		try {
			startup();
		} catch (Exception e) {
			System.out.print(e);	
			System.out.print("Error when starting up");
		}

        gui.setImage(imageIDs.SHOP);

        if(newSaveFolderBool){
            initializePlayer();
            givePlayerStartingItems();
        }


        //Play Loop
        
        gui.printOnGameSide("These are your final stats!");
        player.printStats();
        while(true){
            saveFiles.save(); 
            gui.updatePlayerSide();
            world.menu();
        }
        
    }

    private static void startup(){
        SAVE_FILE_ROOT = System.getProperty("user.dir");
        newSaveFolderBool = new File(SAVE_FILE_ROOT + "\\save_Files").mkdir();
        SAVE_FILE_ROOT = SAVE_FILE_ROOT + "\\save_Files";

        shopitems.createShopItemsArr();
        shopitems.createShop();
        if(!newSaveFolderBool){
            saveFiles.readSave();
        }
        monsterArrayList.createMonsterList();
        gui.setupGui();
        TitleScreen titleScreen = new TitleScreen();
        titleScreen.openScreen();
        synchronized(titleScreen){
            while(TitleScreen.gameOpened == false){
                try{
                    titleScreen.wait();
                }
                catch(Exception e){
                    System.out.println("Error waiting for title screen to open: " + e.getMessage());
                }
            }
        }
        roomFactory.setSeed((new Random()).nextInt());
        
    }

    private static void initializePlayer(){
            //Startup
            gui.printOnGameSide("What is your name young one?");
            String Name = gui.getInput();

            gui.printOnGameSide("Ah, yes, Good day " + Name + " its so good to see you.");
            
            //Create Player
            player.setName(Name);

            //Allocate points
            gui.printOnGameSide("Its time to allocate some skill points!");
            gui.printOnGameSide("Would You like to allocate your own points? ");
            String Response = gui.getInput();

            gui.pushOldText();
            if(response.respondYes(Response))
            {
                gui.printOnGameSide("You have 5 points to spend on 3 different attributes! Choose wisely.");
                player.playerPointAllocation();

            }
            else{
                player.allocateSkillPoints();

            }

            saveFiles.saveGameProgressJSON();
    }

    private static void givePlayerStartingItems(){
        if(player.strength > player.intelligence && player.strength > player.agility){
            player.addItemToPlayer(new club(Quality.BAD), true);
        }
        else if(player.intelligence > player.strength && player.intelligence > player.agility){
            player.addItemToPlayer(new wand(Quality.BAD), true);
        }
        else if(player.agility > player.strength && player.agility > player.intelligence){
            player.addItemToPlayer(new dagger(Quality.BAD), true);
            player.addItemToPlayer(new throwingKnife());
        }
        else{
            player.addItemToPlayer(new club(Quality.BAD), true);
        }

    }
}
