package com.textbasedgame.GUI.GUISegments;

import javax.swing.JPanel;
import javax.swing.JButton;
import com.textbasedgame.GUI.Styles.buttonStyler;
import java.awt.event.ActionListener;
import java.util.Stack;

import com.textbasedgame.GUI.gui;
import com.textbasedgame.GUI.HowToPlayScreen;
import com.textbasedgame.GUI.TitleScreen.TitleScreen;
import java.awt.GridLayout;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import com.textbasedgame.GUI.Screen;

public class TitleScreenButtonBar extends JPanel{
	private static Stack<Screen> stack = new Stack<>();
	private JButton startButton;
	private JButton backButton;
	private JButton howToPlayButton;
	private JButton quitButton;
	private Screen currentScreen;
		public TitleScreenButtonBar(Screen cScreen){
		
			


			// Button container (transparent)
			this.setLayout(new GridLayout(1, 3, 20, 20));
			this.setBorder(new EmptyBorder(10, 20, 10, 20));
			this.setOpaque(false);

			

			startButton = new JButton("Start");
			backButton = new JButton("Back");
			howToPlayButton = new JButton("How To Play");
			quitButton = new JButton("Quit");

			buttonStyler.setDefaultButtonSize(backButton);
			buttonStyler.setDefaultButtonSize(howToPlayButton);
			buttonStyler.setDefaultButtonSize(quitButton);
			buttonStyler.setDefaultButtonSize(startButton);

			buttonStyler.styleTitleScreenButton(startButton, true);
			buttonStyler.styleTitleScreenButton(backButton, true);
			buttonStyler.styleTitleScreenButton(howToPlayButton, true);
			buttonStyler.styleTitleScreenButton(quitButton, true);



			startButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					gui.frame.getContentPane().removeAll();
					if (!TitleScreen.gameOpened && cScreen instanceof TitleScreen) {
						((TitleScreen) cScreen).notifyGame();
						
					}
				}
			});

			backButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					gui.frame.getContentPane().removeAll();
					gui.frame.revalidate();
					stack.pop().openScreen();
				}
			});

			howToPlayButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					stack.push(cScreen);
					(new HowToPlayScreen()).openScreen();
				}
			});

			quitButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					gui.quit();
				}
			});

			if (cScreen instanceof TitleScreen){
				this.add(startButton);
			}
			else{
				this.add(backButton);
			}
			this.add(howToPlayButton);
			this.add(quitButton);

			
		}
}
