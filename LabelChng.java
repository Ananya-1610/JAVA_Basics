import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class LabelChng extends JFrame implements ActionListener{
	JButton button;
	JLabel label;
	
	LabelChng(){
		label = new JLabel("Hello");
		button = new JButton("Click");
		
		add(label);
		add(button);
		
		button.addActionListener(this);
		
		setLayout(new FlowLayout());
		setSize(300,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);		
	}
	public void actionPerformed(ActionEvent e){
		label.setText("Button Clicked!");
	}
	public static void main(String[]args){
		new LabelChng();
	}
}