package com.textbasedgame.GUI;

import java.net.URL;

import javax.swing.ImageIcon;

public class pictureLoader {
    //IMAGES ARE 2266 x 1488 

    private final String IMAGES_PATH = "/images/";
    public enum imageIDs{
        TITLESCREEN, SHOP, LIBRARY, CAVE, BLANK, SWORDROOM, PORTALROOM, SCALES, CAULDRON, CHESTROOM
    };
	/*
	 * @Params imageID
	 * @Returns ImageIcon
	 * Used to get an Image to display on the gui using an identifier
	 * */
    public ImageIcon getImage(imageIDs imageID){
        URL imageUrl;
        switch(imageID){
            case BLANK:
                imageUrl = getClass().getResource(IMAGES_PATH + "Blank.png");
                return new ImageIcon(imageUrl);
            case SHOP:
                imageUrl = getClass().getResource(IMAGES_PATH + "Shop.PNG");
                return new ImageIcon(imageUrl);
            case LIBRARY:
                imageUrl = getClass().getResource(IMAGES_PATH+"Library.PNG");
                return new ImageIcon(imageUrl);
            case CAVE:
                imageUrl = getClass().getResource(IMAGES_PATH+"Cave_1.png");
                return new ImageIcon(imageUrl);
            case SWORDROOM:
                imageUrl = getClass().getResource(IMAGES_PATH+"SwordRoom.png");
                return new ImageIcon(imageUrl);
            case PORTALROOM:
                imageUrl = getClass().getResource(IMAGES_PATH+"Portal.png");
                return new ImageIcon(imageUrl);
            case TITLESCREEN:
                imageUrl = getClass().getResource(IMAGES_PATH+"TitleScreen.png");
                return new ImageIcon(imageUrl);
			case SCALES:
				imageUrl = getClass().getResource(IMAGES_PATH+"Mirror_Scales.png");
               	return new ImageIcon(imageUrl);
			case CAULDRON:
				imageUrl = getClass().getResource(IMAGES_PATH+"Fire_Cauldron.png");
               	return new ImageIcon(imageUrl);
			case CHESTROOM:
				imageUrl = getClass().getResource(IMAGES_PATH+"Chest_Room.png");
               	return new ImageIcon(imageUrl);



        }
        return null;
    }

    public ImageIcon getAppIcon(){
        URL imageUrl = getClass().getResource(IMAGES_PATH + "AppIcon.png");
        return new ImageIcon(imageUrl);
    }
}
