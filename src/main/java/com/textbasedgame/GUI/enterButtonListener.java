package com.textbasedgame.GUI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.textbasedgame.util.response;

public class enterButtonListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        boolean consoleCommand = false;
        String input = gui.inputPanel.textField.getText();
        gui.inputPanel.textField.setText("");

        if(response.quit(input)){
            gui.quit();
        }
        else if(input.toLowerCase().contains("list buffs") || input.toLowerCase().equals("-lb"))
        {
            gui.listBuffs();
            consoleCommand = true;
        }
        else if(input.toLowerCase().contains("show raw stats") || input.toLowerCase().equals("-srs")){
            gui.showRawStats();
            consoleCommand = true;
        }
        else if(input.toLowerCase().equals("clear") || input.toLowerCase().equals("-c")){
            gui.clearTopTextBox();
            consoleCommand = true;
        }
//        else if(input.toLowerCase().equals("pause") || input.toLowerCase().equals("-p")){
//           gui.pauseForUserInput();
//            consoleCommand = true;
//        }

        if(consoleCommand){
            return;
        }
        gui.setInput(input); // Send input to backend
    }

}
