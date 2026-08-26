package com.textbasedgame.GUI.GUISegments;

import javax.swing.JPanel;
import javax.swing.JButton;
import com.textbasedgame.GUI.Styles.buttonStyler;
import java.awt.event.ActionListener;
import com.textbasedgame.GUI.gui;
import com.textbasedgame.GUI.HowToPlayScreen;
import com.textbasedgame.GUI.TitleScreen.TitleScreen;
import java.awt.GridLayout;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;


public class TitleScreenButtonBar extends JPanel{

	JButton startButton;
	JButton howToPlayButton;
	JButton quitButton;

		public TitleScreenButtonBar(){
			// Button container (transparent)
			this.setLayout(new GridLayout(1, 3, 20, 20));
			this.setBorder(new EmptyBorder(10, 20, 10, 20));
			this.setOpaque(false);

			startButton = new JButton("Start");
			howToPlayButton = new JButton("How To Play");
			quitButton = new JButton("Quit");

			buttonStyler.setDefaultButtonSize(startButton);
			buttonStyler.setDefaultButtonSize(howToPlayButton);
			buttonStyler.setDefaultButtonSize(quitButton);

			buttonStyler.styleTitleScreenButton(startButton, true);
			buttonStyler.styleTitleScreenButton(howToPlayButton, true);
			buttonStyler.styleTitleScreenButton(quitButton, true);



			startButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					gui.frame.getContentPane().removeAll();
					gui.runGui();
					synchronized(TitleScreen.class){
						TitleScreen.gameOpened = true;
						TitleScreen.class.notify();
					}
				}
			});

			howToPlayButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					
					HowToPlayScreen.openScreen();
				}
			});

			quitButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					gui.quit();
				}
			});

			this.add(startButton);
			this.add(howToPlayButton);
			this.add(quitButton);
		}
}
