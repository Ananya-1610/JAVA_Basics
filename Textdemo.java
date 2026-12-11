import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Textdemo extends JFrame implements ActionListener{
	JTextField text;
	JLabel label;
	
	Textdemo(){
		text = new JTextField(15);
		label = new JLabel("Enter your name : ");
		
		add(text);
		add(label);
		
		text.addActionListener(this);
		
		setLayout(new FlowLayout());
		setSize(300,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}
	public void actionPerformed(ActionEvent e){
		label.setText("Sairam "+text.getText());
	}
	public static void main(String[]args){
		new Textdemo();
	}
}
