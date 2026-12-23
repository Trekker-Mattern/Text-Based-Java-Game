package com.textbasedgame.util;
public class response{

    public static boolean respondYes(String response){

        response = response.toLowerCase();
        if (response.contains("Ye") || response.contains("Sure") || response.contains("ye") || response.contains("sure") || response.strip().equals("y"))
            return true;
    	return false;

    }



    public static boolean respondRun(String response){
        response = response.toLowerCase();
        if (response.contains("run") || response.equals("r"))
            return true;
		return false;
    }
	
    public static boolean respondNo(String response){
        response = response.toLowerCase();
        if (response.contains("No") || response.contains("Na") || response.contains("no") || response.contains("na"))
            return true;
		return false;
    }

    public static boolean quit(String response){
        response = response.toLowerCase();
        if(response.contains("exit")  || response.contains("Exit") || response.contains("Leave") || response.contains("leave") || response.contains("quit") || response.contains("Quit")){
            return true;
        }
        return false;
    }
    public static boolean Shop(String response){
        response = response.toLowerCase();
        if(response.contains("Shop")  || response.contains("shop") || response.equals("s")){
            return true;
        }
        return false;
    }
    public static boolean Save(String response){
        response = response.toLowerCase();
        if(response.contains("Save")  || response.contains("save")){
            return true;
        }
        return false;
    }
    public static boolean Dungeon(String response){
        response = response.toLowerCase();
        if(response.contains("dungeon")  || response.contains("Dungeon") || response.equals("d")){
            return true;
        }
        return false;
    }
    public static boolean Items(String response){
        response = response.toLowerCase();
        if(response.contains("items")  || response.contains("Items") || response.contains("Item") || response.contains("item") || response.equals("i")){
            return true;
        }
        return false;
    }

    public static boolean keyItems(String response){
        response = response.toLowerCase();
        if(response.contains("key item") || response.contains("key")){
            return true;
        }
        return false;
    }

    public static boolean respondFight(String response){
        response = response.toLowerCase();
        if(response.contains("fight")  || response.contains("attack") || response.contains("brawl") || response.contains("kill") || response.equals("f")){
            return true;
        }
        return false;
    }
    public static boolean Left(String response){
        response = response.toLowerCase();
        if(response.contains("left")){return true;}
        return false;
    }

    public static boolean respondSell(String response){
        response = response.toLowerCase();
        if(response.contains("sell")){return true;}
        return false;
    }

    public static Integer parseInt(String response, boolean negativeAllowed, boolean zeroAllowed){
        try{
            Integer retVal = Integer.parseInt(response);
            if(!negativeAllowed && retVal < 0){
                return -1;
            }
            if(!zeroAllowed && retVal == 0){
                return -1;
            }
            return retVal;
        }
        catch(NumberFormatException e){
            return -1;
        }
    }
}

