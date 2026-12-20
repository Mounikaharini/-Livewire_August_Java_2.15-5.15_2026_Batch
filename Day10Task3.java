package project;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
class loginPage implements ActionListener{
	static JFrame f;
	static JLabel title;
	static JLabel un;
	static JTextField unData;
	static JLabel ps;
	static JPasswordField psData;
	static JButton submit;
	
	public void login() {
		
		f = new JFrame("Login Page");
		f.setSize(1600, 850);
		f.setLayout(null);
		f.getContentPane().setBackground(Color.pink);
		f.setVisible(true);
		
		title = new JLabel("Welcome to Login Page");
		title.setBounds(500, 100, 500, 50);
		title.setForeground(Color.black);
		title.setFont(new Font("calibri",Font.HANGING_BASELINE, 50));
		f.add(title);
		
		un = new JLabel("Username");
		un.setBounds(600, 250, 200, 50);
		un.setForeground(Color.black);
		un.setFont(new Font("calibri",Font.HANGING_BASELINE, 20));
		f.add(un);
		
		unData = new JTextField();
		unData.setBounds(600, 300, 400, 40);
		unData.setBackground(Color.pink);
		unData.setForeground(Color.black);
		unData.setFont(new Font("calibri",Font.HANGING_BASELINE, 20));
		f.add(unData);
		
		ps = new JLabel("Password");
		ps.setBounds(600, 350, 400, 50);
		ps.setForeground(Color.black);
		ps.setFont(new Font("calibri",Font.HANGING_BASELINE, 20));
		f.add(ps);
		
		psData = new JPasswordField();
		psData.setBounds(600, 400, 400, 40);
		psData.setBackground(Color.pink);
		psData.setForeground(Color.black);
		psData.setFont(new Font("calibri",Font.HANGING_BASELINE, 20));
		f.add(psData);
		
		submit = new JButton("Click to Login :)");
		submit.setBounds(600, 500, 400, 40);
		submit.setBackground(Color.black);
		submit.setForeground(Color.pink);
		submit.setFont(new Font("calibri",Font.HANGING_BASELINE, 20));
		f.add(submit);
		submit.addActionListener(this);

	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String username = unData.getText();
		String password = psData.getText();
		
		if(e.getSource()==submit) {
			if(username.equals("") || password.equals("")) {
				JOptionPane.showMessageDialog(f, "Fill all Details");
			}
			else {
				if(username.equals("admin")) {
					if(password.equals("admin123")) {
						JOptionPane.showMessageDialog(f, "Login Successfull");
					}
					else {
						JOptionPane.showMessageDialog(f, "Password is Incorrect");
					}
				}
				else {
					JOptionPane.showMessageDialog(f, "Username is incorrect");
				}
			}
		}
		
		
	}
}

public class login{
	
	public static void main(String[] args) {
		loginPage l = new loginPage();
		l.login();
	}
}
