import javax.swing.*;
import java.awt.*;

class Card{
	public static void main(String[]args){
		JFrame f = new JFrame("Card Layout Example");
		
		CardLayout card = new CardLayout();
		JPanel panel = new JPanel(card);
		
		JPanel p1 = new JPanel();
		p1.add(new JLabel("Login Page"));
		
		JPanel p2 = new JPanel();
		p2.add(new JLabel("Registration Page"));
		
		panel.add(p1,"login");
		panel.add(p2,"register");
		
		JButton next = new JButton("Next");
		
		next.addActionListener(e-> card.next(panel));
		
		f.add(panel,BorderLayout.CENTER);
		f.add(next,BorderLayout.SOUTH);
		
		
		f.setSize(400,250);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}