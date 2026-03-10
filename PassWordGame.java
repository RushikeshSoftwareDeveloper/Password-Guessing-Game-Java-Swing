package com.PassWord;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class PassWordGame extends JFrame implements ActionListener {

	
	private JTextField passwordField;
	private JButton checkButton;
	private JLabel resJLabel;
	
	private String correctPassword="27043108";
	
	private int attempts =3;
	
	public PassWordGame () {
		
		setTitle("Password Guessing Game: ");
		setSize(300,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		JLabel label = new JLabel("Enter Password: ");
		
		passwordField = new JTextField(10);
		
		checkButton = new JButton("Check");
		checkButton.addActionListener(this);
		
		resJLabel= new JLabel("Attempts left: 3");
		
		add(label);
		add(passwordField);
		add(checkButton);
		add(resJLabel);
		
		setVisible(true);
		
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		String userInput = passwordField.getText();
		
		if(userInput.equals(correctPassword)) {
			
			resJLabel.setText("Access Granted");
		}else {
			
			attempts--;
			
			if(attempts > 0) {
				resJLabel.setText("Wrong!!! Attempts left: "+ attempts);
			}
			else {
				resJLabel.setText("Access Denied!!!");
				checkButton.setEnabled(false);
			}
		}
		
	}
	
	public static void main(String[] args) {
		new PassWordGame();
	}
	

}
