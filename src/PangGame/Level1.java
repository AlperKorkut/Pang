package PangGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Level1 extends JLayeredPane {
	
		boolean level1Started = false;
		boolean level1Over = false;
	
	
	public Level1(){
		
		Random random = new Random();
		int randomBackgroundNumber = random.nextInt(50) + 1;
		
		ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("/assets/Backgrounds/Background" + randomBackgroundNumber + ".png"));
		JLabel background = new JLabel(backgroundIcon);
		background.setBounds(0, 0, 960, 520);
		
		ImageIcon foregroundIcon = new ImageIcon(getClass().getResource("/assets/Foreground/Foreground2.png"));
		JLabel foreground = new JLabel(foregroundIcon);
		foreground.setBounds(0, 0, 960, 520);
		
		add(background,Integer.valueOf(0));
		add(foreground, Integer.valueOf(1));
		
		setFocusable(true);
		setVisible(true);
	}
	
}
