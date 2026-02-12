package PangGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Pang extends JLayeredPane{
	
	int difficultyLevel;
	JLabel playerImageRight;
	JLabel playerImageLeft;
	JLabel hook;
	int playerX = 50;
	int hookY = 360;
	boolean newGameStarted = false;
	ImageIcon[] playerImagesRight = new ImageIcon[5];
	ImageIcon[] playerImagesLeft = new ImageIcon[5];
	ImageIcon[] hooks = new ImageIcon[70];
	boolean alreadyGoingRight = false;
	boolean alreadyGoingLeft = false;
	boolean hookAlreadyThrown = false;
	GameTimeCountdown timeCountdown = new GameTimeCountdown();
	
	public Pang() {
		
	}
	
	public Pang(int selectedDifficultyLevel) {
		
		
		int rightArrayIndex = 0;
		int leftArrayIndex = 0;
		while(rightArrayIndex < 5) {
			int rightImageNumber = 1 + rightArrayIndex;
			playerImagesRight[rightArrayIndex] = new ImageIcon(getClass().getResource("/assets/Player/player1_" + rightImageNumber + ".png"));
			rightArrayIndex++;
		}
		while(leftArrayIndex < 5) {
			int leftImageNumber = leftArrayIndex + 23;
			playerImagesLeft[leftArrayIndex] = new ImageIcon(getClass().getResource("/assets/Player/player1_" + leftImageNumber + ".png"));
			leftArrayIndex++;
		}
		
		int hookArrayIndex = 0;
		while(hookArrayIndex < 70) {
			int hookNumber = 1 + hookArrayIndex;
			hooks[hookArrayIndex] = new ImageIcon(getClass().getResource("/assets/hooks/hook" + hookNumber + ".png"));
			hookArrayIndex++;
		}

		
		
		Game.keyListenerGame = new KeyListener() {
			public void keyTyped(KeyEvent e) {
				
			}
			
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_D) {
					if(playerX < 875) {
						playerX = playerX + 3;
						playerImageRight.setBounds(playerX, 435, 58, 64);
						playerImageLeft.setBounds(playerX, 435, 58, 64);
					}
					Thread playerRightThread = new Thread() {
						public void run() {
							int rightThreadIndex = 0;
							if(!alreadyGoingRight) {
								alreadyGoingRight = true;
								while(rightThreadIndex < 5) {
									playerImageRight.setIcon(playerImagesRight[rightThreadIndex]);
									rightThreadIndex++;
									try {
										Thread.sleep(250);
									}
									catch(InterruptedException exception) {
										
									}
								}
								alreadyGoingRight = false;
							}
						}
					};
					playerRightThread.start();
					playerImageRight.setVisible(true);
					playerImageLeft.setVisible(false);
				}
				if(e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_A) {
					if(playerX > 25) {
						playerX = playerX - 3;
						playerImageRight.setBounds(playerX, 435, 58, 64);
						playerImageLeft.setBounds(playerX, 435, 58, 64);
					}
					Thread playerLeftThread = new Thread() {
						public void run() {
							int leftThreadIndex = 0;
							if(!alreadyGoingLeft) {
								alreadyGoingLeft = true;
								while(leftThreadIndex < 5) {
									playerImageLeft.setIcon(playerImagesLeft[leftThreadIndex]);
									leftThreadIndex++;
									try {
										Thread.sleep(250);
									}
									catch(InterruptedException exception) {
										
									}
								}
								alreadyGoingLeft = false;
							}
						}
					};
					playerLeftThread.start();
					playerImageRight.setVisible(false);
					playerImageLeft.setVisible(true);
				}
				
				if(e.getKeyCode() == KeyEvent.VK_SPACE) {
					hook.setVisible(true);
					int hookX = playerX + 25;
					int firstHookY = hookY;
					hook.setBounds(hookX, hookY, hook.getWidth(), hook.getHeight());
					Thread hookThread = new Thread() {
						public void run() {
							int hookThreadIndex = 0;
							while(hookThreadIndex < 70) {
								hookY = hookY - 4;
								hook.setIcon(hooks[hookThreadIndex]);
								hook.setBounds(hookX, hookY, hooks[hookThreadIndex].getIconWidth(), hooks[hookThreadIndex].getIconHeight());
								hookThreadIndex++;
								try {
									Thread.sleep(25);
								}
								catch(InterruptedException exception) {
									
								}
								hook.setIcon(null);
							}
						}
					};
					hookThread.start();
					hookY = 360;
				}
				
			}
			
			public void keyReleased(KeyEvent e) {
				playerImageRight.setIcon(new ImageIcon(getClass().getResource("/assets/Player/player1_16.png")));
				playerImageLeft.setIcon(new ImageIcon(getClass().getResource("/assets/Player/player1_16.png")));
			}
		};
		
		difficultyLevel = selectedDifficultyLevel;
		setBounds(0, 0, 976, 559);
		
		ImageIcon playerImageRightIcon = new ImageIcon(getClass().getResource("/assets/Player/player1_1.png"));
		playerImageRight = new JLabel(playerImageRightIcon);
		playerImageRight.setBounds(playerX, 435, 58, 64);
		ImageIcon playerImageLeftIcon = new ImageIcon(getClass().getResource("/assets/Player/player1_23.png"));
		playerImageLeft = new JLabel(playerImageLeftIcon);
		playerImageLeft.setBounds(playerX, 435, 58, 64);
		
		ImageIcon hookIcon = new ImageIcon(getClass().getResource("/assets/hooks/hook1.png"));
		hook = new JLabel(hookIcon);
		hook.setBounds(playerX, hookY, 20, 70);
		
		ImageIcon backgroundImage1Icon = new ImageIcon(getClass().getResource("/assets/Backgrounds/Background1.png"));
		JLabel backgroundImage1 = new JLabel(backgroundImage1Icon);
		backgroundImage1.setBounds(0, 0, 960, 520);
		newGameStarted = true;
		
		ImageIcon baloonIcon = new ImageIcon(getClass().getResource("/assets/baloons/red_baloon1.png"));
		JLabel baloon = new JLabel(baloonIcon);
		baloon.setBounds(150, 80, 50 ,40);
		
		timeCountdown = new GameTimeCountdown();
		timeCountdown.countdownThread.start();
		
		
		if(this.difficultyLevel == 1) {
			add(backgroundImage1, Integer.valueOf(0));
			add(playerImageRight, Integer.valueOf(1));
			add(playerImageLeft, Integer.valueOf(1));
			add(hook, Integer.valueOf(2));
			add(baloon, Integer.valueOf(3));
			playerImageRight.setVisible(true);
			playerImageLeft.setVisible(false);
			hook.setVisible(false);
			baloon.setVisible(true);
			setVisible(true);
		}
		
		else if(this.difficultyLevel == 2) {
			add(backgroundImage1, Integer.valueOf(0));
			add(playerImageRight, Integer.valueOf(1));
			add(playerImageLeft, Integer.valueOf(1));
			add(hook, Integer.valueOf(2));
			playerImageRight.setVisible(true);
			playerImageLeft.setVisible(false);
			hook.setVisible(false);
			setVisible(true);
		}
		
		else if(this.difficultyLevel == 3) {
			add(backgroundImage1, Integer.valueOf(0));
			add(playerImageRight, Integer.valueOf(1));
			add(playerImageLeft, Integer.valueOf(1));
			add(hook, Integer.valueOf(2));
			playerImageRight.setVisible(true);
			playerImageLeft.setVisible(false);
			hook.setVisible(false);
			setVisible(true);
		}
		
		else {
			JOptionPane difficultyNotSelected = new JOptionPane("Please select a difficulty level from Options -> Difficulty in order to start a new game.");
			JDialog difficultyNotSelectedDialog = difficultyNotSelected.createDialog("Difficulty Not Selected");
			difficultyNotSelectedDialog.setVisible(true);
		}
	}
	
	

	
}
