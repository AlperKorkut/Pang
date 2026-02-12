package PangGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Player implements Comparable<Player> {
	
	String username;
	String password;
	ArrayList<Integer> scores = new ArrayList<Integer>();
	int highestScore;
	
	public Player(String username, String password) {
		
		this.username = username;
		this.password = password;
		if(!scores.isEmpty()) {
			this.highestScore = Collections.max(scores);
		}
		
	}
	
	@Override
	public int compareTo(Player otherPlayer) {
		return this.highestScore - otherPlayer.highestScore;
	}
	
	@Override
	public String toString() {
		return username;
	}
}
