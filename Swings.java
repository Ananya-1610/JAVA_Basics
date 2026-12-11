/*import javax.swing.*;
import java.awt.*; - Abstract Window Tool
import java.awt.event.*;
Swings - GUI tool - JButton
java.awt - eg.Botton

JFrame - main window of a swing application*/

import javax.swing.*;
class Swings{
	public static void main(String[]args){
		JFrame frame = new JFrame("Aum Sri Sai Ram");
		
		JLabel label = new JLabel("Labels inserted");
		frame.add(label);
		
		JButton button = new JButton("Click Me");
		frame.add(button);
		
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
