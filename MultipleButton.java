import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MultipleButton extends JFrame implements ActionListener{
	JButton red,blue,green;
	JLabel label;
	
	MultipleButton(){
		red = new JButton("Red");
		blue = new JButton("Blue");
		green = new JButton("Green");
		
		label = new JLabel("Select a colour");
		
		add(red);
		add(blue);
		add(green);
		add(label);
		
		red.addActionListener(this);
		blue.addActionListener(this);
		green.addActionListener(this);
		
		setLayout(new FlowLayout());
		setSize(300,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource()==red){
			label.setText("Red Selected");
		}
		if(e.getSource()==blue){
			label.setText("Blue Selected");
		}
		if(e.getSource()==green){
			label.setText("Green Selected");
		}
	}
	public static void main(String[]args){
		new MultipleButton();
	}
}