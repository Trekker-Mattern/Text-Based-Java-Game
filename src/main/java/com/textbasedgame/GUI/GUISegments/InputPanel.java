package com.textbasedgame.GUI.GUISegments;
import javax.swing.JButton;
import javax.swing.JPanel;
import com.textbasedgame.GUI.enterButtonListener;
import com.textbasedgame.GUI.gui;
import com.textbasedgame.GUI.Styles.buttonStyler;
import com.textbasedgame.Moves.*;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Dimension;
import java.awt.Color;
import java.util.ArrayList;


public class InputPanel extends JPanel{

	private JButton enterButton;
	public JTextField textField;

	public InputPanel(){

		setRegularInputMode();
        
	}

	public void setRegularInputMode(){
		removeAll();
		//Create the text input panel
        enterButton = new JButton("Enter");
        
        //Button Styling
        enterButton.setFocusable(false);
        enterButtonListener buttonListener = new enterButtonListener();
        enterButton.addActionListener(buttonListener);
        buttonStyler.styleEnterButton(enterButton);
        

        //TextField Styling
        textField = new JTextField(45);
        textField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        textField.setForeground(Color.BLACK);
        textField.setSize(new Dimension(110, 90));

        this.add(textField);
        this.add(enterButton);
        this.setBackground(Color.gray);
		if (gui.inputPanel != null && gui.inputPanel.getInputButton() != null) {
			gui.frame.getRootPane().setDefaultButton(gui.inputPanel.getInputButton());
		}
	}

	public void setMovesetInputMode(ArrayList<Move> moveset){ 
		removeAll();
		for(Move move : moveset){

			JButton bttn = new JButton();
			bttn.setText(move.toString());
			bttn.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					gui.setInput(move);
				}
			});
			buttonStyler.styleMoveButton(bttn, move.getMoveType());
			this.add(bttn);
		}
		revalidate();
		repaint();
	}

	
	public JButton getInputButton(){return enterButton;}

}
