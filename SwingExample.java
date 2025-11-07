import javax.swing.*;
import java.util.*;
public class SwingExample{
	public static void main(String args[]){
		JFrame f = new JFrame();
		JLabel l1 = new JLabel("Username :");
		JTextField f1 = new JTextField();
		JLabel l2 = new JLabel("Password :");
		JTextField f2 = new JTextField();
		JButton b = new JButton("LOGIN");
		b.setBounds(550,200,100,30);
		l2.setBounds(450,100,200,30);
		f2.setBounds(550,100,200,30);
		f1.setBounds(550,50,200,30);
		l1.setBounds(450,50,200,30);
		f.add(l2);
		f.add(f2);
		f.add(f1);
		f.add(l1);
		f.add(b);
		f.setSize(1600,800);
		f.setLayout(null);
		f.setVisible(true);
	}
}
	
	