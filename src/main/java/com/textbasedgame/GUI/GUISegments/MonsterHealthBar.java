package com.textbasedgame.GUI.GUISegments;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.OverlayLayout;
import javax.swing.border.BevelBorder;
import javax.swing.plaf.basic.BasicProgressBarUI;

public class MonsterHealthBar extends JPanel{
    JProgressBar monsterHealthBar;
    String monsterName;
    TextPanel recentTextPanel;
    JLabel monsterNameLabel;


    public MonsterHealthBar(int monsterCurrHealth, int monsterMaxHealth, String monsterName, TextPanel recentTextPanel){
        if(monsterMaxHealth <= 0){
            monsterMaxHealth = 1;
        }
        this.monsterName = monsterName;
        this.recentTextPanel = recentTextPanel;
        monsterHealthBar = new JProgressBar(0, monsterMaxHealth);
        monsterHealthBar.setValue(Math.clamp(monsterCurrHealth, 0, monsterMaxHealth));
        monsterHealthBar.setStringPainted(true);
        monsterHealthBar.setString(Math.clamp(monsterCurrHealth, 0, monsterMaxHealth) + " / " + monsterMaxHealth);
        monsterHealthBar.setStringPainted(true);
        

        Dimension size = new Dimension(400, 20);
        monsterHealthBar.setPreferredSize(size);
        monsterHealthBar.setMaximumSize(size);
        monsterHealthBar.setMinimumSize(size);
        
        monsterHealthBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        //set color of the health bar based on health percentage
        // avoid devision by zero error
        if(monsterMaxHealth <= 0){
            monsterMaxHealth = 1;
        }

        int red = Math.clamp((int)(255 - 255*((monsterCurrHealth * 1.0) / monsterMaxHealth)), 0, 255);
        int green = Math.clamp((int)(255*(monsterCurrHealth * 1.0 / monsterMaxHealth)), 0, 255);
        monsterHealthBar.setForeground(new Color(red, green, 0));
        monsterHealthBar.setBackground(null);
        monsterHealthBar.setBorder(new BevelBorder(0, Color.black, Color.black));
        monsterHealthBar.setUI(new BasicProgressBarUI() {
            protected Color getSelectionBackground() { return Color.BLACK; }
            protected Color getSelectionForeground() { return Color.BLACK; }
        });

        setLayout(new OverlayLayout(this));
        setOpaque(false);
        add(new JLabel("---- " + monsterName + " ----"));
        add(monsterHealthBar);
        recentTextPanel.revalidate();


    }

    public void updateMonsterHealthBar(int monsterCurrHealth, int monsterMaxHealth){
        if(monsterHealthBar == null){
            return;
        }
        monsterHealthBar.setMaximum(monsterMaxHealth);
        monsterHealthBar.setValue(Math.clamp(monsterCurrHealth, 0, monsterMaxHealth));
        monsterHealthBar.setString(Math.clamp(monsterCurrHealth, 0, monsterMaxHealth) + " / " + monsterMaxHealth);
        //set color of the health bar based on health percentage
        // avoid devision by zero error
        if(monsterMaxHealth <= 0){
            monsterMaxHealth = 1;
        }

        int red = Math.clamp((int)(255 - 255*((monsterCurrHealth * 1.0) / monsterMaxHealth)), 0, 255);
        int green = Math.clamp((int)(255*(monsterCurrHealth * 1.0 / monsterMaxHealth)), 0, 255);
        monsterHealthBar.setForeground(new Color(red, green, 0));
    }

}
