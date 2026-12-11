import javax.swing.*;
import java.awt.event.*;

class ActionList extends JFrame implements ActionListener{
	JButton button;
	ActionList(){
		button = new JButton("Click the button");
		add(button);
		
		button.addActionListener(this);
		
		setSize(300,200);
		setLayout(new java.awt.FlowLayout());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}
	public void actionPerformed(ActionEvent e){
		System.out.println("Button Clicked");
	}
	public static void main(String[]args){
		new ActionList();
	}
}