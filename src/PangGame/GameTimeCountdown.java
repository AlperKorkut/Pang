package PangGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class GameTimeCountdown extends JPanel {
	
	int time = 90;
	JLabel timeLabel = new JLabel();
	Thread countdownThread;
	
	public GameTimeCountdown() {
		setSize(100, 100);
		countdownThread = new Thread() {
			public void run() {
				while(time > 0) {
					time--;
					timeLabel.setText("" + time);
					try {
						Thread.sleep(1000);
					}
					catch(InterruptedException exception) {
						
					}
				}
				timeLabel.setText("Time's up!");
			}
		};
		setVisible(true);
		add(timeLabel);
	}
	
}
