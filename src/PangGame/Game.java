package PangGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Game extends JFrame{
	
	MenuBar menuBar;
	static KeyListener keyListenerGame;
	static ArrayList<Player> players = new ArrayList<Player>();
	
	public Game(){
		setLayout(new BorderLayout());
		menuBar = new MenuBar();
		add(menuBar, BorderLayout.NORTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(976,584);
		setFocusable(true);
		setResizable(false);
		setVisible(true);
		/*boolean tr = true;
		while(tr) {
			if(menuBar.pang.newGameStarted) {
				tr = false;
			}
		}*/
		while(!menuBar.pang.newGameStarted) {
			add(menuBar.pang, BorderLayout.CENTER);
		}
		add(menuBar.pang, BorderLayout.CENTER);
		addKeyListener(keyListenerGame);
		add(menuBar.pang.timeCountdown, BorderLayout.SOUTH);

	}

	public static void main(String[] args) {
		
		Game game = new Game();
	}

}
