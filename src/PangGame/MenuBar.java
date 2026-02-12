package PangGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class MenuBar extends JMenuBar{
	
	Pang pang = new Pang();
	
	Button gameButton = new Button("Game");
	Button optionsButton = new Button("Options");
	Button helpButton = new Button("Help");
	
	JPopupMenu gameMenu = new JPopupMenu(); // Game Menu and it's button(s)
	Button registerButton = new Button("Register");
	Button loginButton = new Button("Login");
	Button newGameButton = new Button("New Game");
	Button quitButton = new Button("Quit");
	
	JPopupMenu optionsMenu = new JPopupMenu();  //  Options Menu and it's button(s)
	Button historyButton = new Button("History");
	Button highScoreButton = new Button("High Score");
	Button difficultyButton = new Button("Difficulty");
	
	JFrame difficultyMenu = new JFrame("Difficulty");  // Difficulty Menu and it's button(s)
	ButtonGroup difficultyButtons = new ButtonGroup();
	JRadioButton noviceDifficultyButton = new JRadioButton("Novice Difficulty");
	JRadioButton intermediateDifficultyButton = new JRadioButton("Intermediate Difficulty");
	JRadioButton advancedDifficultyButton = new JRadioButton("Advanced Difficulty");
	
	JPopupMenu helpMenu = new JPopupMenu();  // Help Menu and it's button(s)
	Button aboutButton = new Button("About");
	
	static Player currentPlayer;
	static String currentPlayerInfo;
	static boolean loggedIn = false;
	
	int selectedDifficultyLevel = 0;
	
	
	public MenuBar() {
		super();
		add(gameButton);  //   Main Menu
		add(optionsButton);
		add(helpButton);
		
		gameMenu.add(registerButton); // Game Menu
		gameMenu.add(loginButton);
		gameMenu.add(newGameButton);
		gameMenu.add(quitButton);
		
		optionsMenu.add(historyButton);  //  Options Menu
		optionsMenu.add(highScoreButton);
		optionsMenu.add(difficultyButton);
		
		helpMenu.add(aboutButton);  //  Help Menu
		
		JDialog registerPage = new JDialog();  //    Register Page
		registerPage.setTitle("Register");
		registerPage.setLayout(new FlowLayout());
		Button confirmRegister = new Button("Register");
		Button getHelpRegister = new Button("Help");
		JTextField nameFieldRegister = new JTextField(12);
		JPasswordField passwordFieldRegister = new JPasswordField(12);
		registerPage.add(new JLabel("Name        "));
		registerPage.add(nameFieldRegister);
		registerPage.add(new JLabel("Password"));
		registerPage.add(passwordFieldRegister);
		registerPage.add(confirmRegister);
		registerPage.add(getHelpRegister);
		
		JOptionPane registerHelpPage = new JOptionPane("Enter the name and the password you want to register with please.", JOptionPane.INFORMATION_MESSAGE);  // Reigster Help
		JDialog registerHelpPageDialog = registerHelpPage.createDialog("Help");
		
		JDialog loginPage = new JDialog();  // Login Page
		loginPage.setTitle("Login");
		loginPage.setLayout(new FlowLayout());
		Button confirmLogin = new Button("Login");
		Button getHelpLogin = new Button("Help");
		JTextField nameFieldLogin = new JTextField(12);
		JPasswordField passwordFieldLogin = new JPasswordField(12);
		loginPage.add(new JLabel("Name        "));
		loginPage.add(nameFieldLogin);
		loginPage.add(new JLabel("Password"));
		loginPage.add(passwordFieldLogin);
		loginPage.add(confirmLogin);
		loginPage.add(getHelpLogin);
		
		JDialog historyPage = new JDialog();
		historyPage.setTitle("History");
		
		JDialog highScorePage = new JDialog();
		highScorePage.setTitle("High Scores");
		
		difficultyMenu.setLayout(new FlowLayout());
		difficultyMenu.setSize(250, 150);  // Difficulty Selection Page
		difficultyMenu.add(noviceDifficultyButton);
		difficultyMenu.add(intermediateDifficultyButton);
		difficultyMenu.add(advancedDifficultyButton);
		difficultyButtons.add(noviceDifficultyButton);
		difficultyButtons.add(intermediateDifficultyButton);
		difficultyButtons.add(advancedDifficultyButton);
		
		gameButton.setFocusable(false);
		optionsButton.setFocusable(false);
		helpButton.setFocusable(false);
		registerButton.setFocusable(false);
		loginButton.setFocusable(false);
		newGameButton.setFocusable(false);
		quitButton.setFocusable(false);
		
		JOptionPane loginHelpPage = new JOptionPane("Enter your name and your password to their respective boxes please.", JOptionPane.INFORMATION_MESSAGE);  //  Login Help
		JDialog loginHelpPageDialog = loginHelpPage.createDialog("Help");
		
		JOptionPane nonExistentUserPage = new JOptionPane("The user does not exist. Please enter the information of an existent user.", JOptionPane.ERROR_MESSAGE);  //  Non Existent User Error Message
		JDialog nonExistentUserPageDialog = nonExistentUserPage.createDialog("Error");
		
		JOptionPane notLoggedInPage = new JOptionPane("You are not logged in. You need to login in order to play the game.", JOptionPane.ERROR_MESSAGE);
		JDialog notLoggedInPageDialog = notLoggedInPage.createDialog("Error");
		
		JOptionPane aboutPage = new JOptionPane("Name and Surname: Alper Korkut \n School Number: 20230702083 \n E-Mail: alper.korkut@std.yeditepe.edu.tr", JOptionPane.INFORMATION_MESSAGE);
		JDialog aboutPageDialog = aboutPage.createDialog("About");
		
		
		registerButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e1) {
				registerPage.setSize(250,150);
				registerPage.setResizable(false);
				registerPage.setVisible(true);


			}
		});
		
		confirmRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e4) {
				String usernameRegister = nameFieldRegister.getText();
				String passwordRegister = new String(passwordFieldRegister.getPassword());
				try {
					FileWriter userDataWriter = new FileWriter("UserData.txt", true);
					BufferedWriter bufferedUserDataWriter = new BufferedWriter(userDataWriter);
					bufferedUserDataWriter.write(usernameRegister + " " + passwordRegister + " " + 0 + " " + 0);
					bufferedUserDataWriter.newLine();
					bufferedUserDataWriter.close();
					userDataWriter.close();
					nameFieldRegister.setText("");
					passwordFieldRegister.setText("");
					registerPage.dispose();
				}
				catch(IOException exception){
					System.out.println(exception.getMessage());
				}
			
			}
		});
		
		getHelpRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e5) {
				registerHelpPageDialog.setVisible(true);
			}
		});
		
		ActionListener loginActionListener = new ActionListener() { // Action Listener for the Login Button in the Game Menu
			public void actionPerformed(ActionEvent e2) {           // I did it like this because I needed to use the menu for
				loginPage.setSize(250,150);                         // when a user tries to start a new game without logging in
				loginPage.setResizable(false);
				loginPage.setVisible(true);
			}
		};
		
		getHelpLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e7) {
				loginHelpPageDialog.setVisible(true);
			}
		});
		
		confirmLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e6) {
				String usernameLogin = nameFieldLogin.getText();
				String passwordLogin = new String(passwordFieldLogin.getPassword());
				try {
					FileReader userDataReader = new FileReader("UserData.txt");
					BufferedReader bufferedUserDataReader = new BufferedReader(userDataReader);
					String lineToRead;
					int whichLine = 1;
					boolean existentUser = false;
					while((lineToRead = bufferedUserDataReader.readLine()) != null) {
						if(lineToRead.contains(usernameLogin + " " + passwordLogin)) {
							currentPlayerInfo = lineToRead;
							Iterator<Player> playersIterator = Game.players.iterator();
							boolean playerAlreadyInList = false;
							while(playersIterator.hasNext()) {
								Player playerToCheck = playersIterator.next();
								if(playerToCheck.username.equals(usernameLogin)) {
									currentPlayer = playerToCheck;
									playerAlreadyInList = true;
								}
							}
							if(!playerAlreadyInList) {
								Game.players.add(new Player(usernameLogin, passwordLogin));
								currentPlayer = Game.players.getLast();
							}
							existentUser = true;
							loggedIn = true;
							nameFieldLogin.setText("");
							passwordFieldLogin.setText("");
							loginPage.dispose();
						}
						whichLine++;
					}
					if(!existentUser) {
						nonExistentUserPageDialog.setVisible(true);
						nameFieldLogin.setText("");
						passwordFieldLogin.setText("");
					}
					nameFieldLogin.setText("");
					passwordFieldLogin.setText("");
				}
				catch(IOException exception) {
					System.out.println(exception.getMessage());
				}
			}
		});
		
		loginButton.addActionListener(loginActionListener);
		
		newGameButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e3) {
				if(loggedIn) {
					pang = new Pang(selectedDifficultyLevel);
				}
				else {
					notLoggedInPageDialog.setVisible(true);
					loginActionListener.actionPerformed(new ActionEvent(loginButton, ActionEvent.ACTION_PERFORMED, loginButton.getActionCommand()));
				}   // Does what the login button does if the user is not logged in
			}
		});
		
		quitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e4) {
				System.exit(1);
			}
		});
		
		
		gameButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				gameMenu.show(gameButton, 0, 25);
			}
		});
		
		optionsButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				optionsMenu.show(optionsButton, 0, 25);
			}
		});
		
		historyButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e2) {
				historyPage.setVisible(true);
			}
		});
		
		highScoreButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e3) {
				highScorePage.setVisible(true);;
			}
		});
		
		difficultyButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e4) {
				difficultyMenu.setVisible(true);
			}
		});
		
		noviceDifficultyButton.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent event) {
				selectedDifficultyLevel = 1;
			}
		});
		
		intermediateDifficultyButton.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent event) {
				selectedDifficultyLevel = 2;
			}
		});
		
		advancedDifficultyButton.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent event) {
				selectedDifficultyLevel = 3;
			}
		});
		
		helpButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				helpMenu.show(helpButton, 0, 25);
			}
		});
		
		aboutButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e2) {
				aboutPageDialog.setVisible(true);
			}
		});
		
	}
	
}
