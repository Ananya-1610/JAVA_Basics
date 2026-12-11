import javax.swing.*;
import java.awt.*;

class GridBag{
	public static void main(String[]args){
		JFrame f = new JFrame("Grid Bag Layout Example");
		
		f.setLayout(new GridBagLayout());
		
		GridBagConstraints gbc = new GridBagConstraints();
		
		gbc.gridx = 0;
		gbc.gridy = 0;
		f.add(new JLabel("Name : "),gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 0;
		f.add(new JTextField(15),gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 1;
		f.add(new JLabel("Age : "),gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 1;
		f.add(new JTextField(15),gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 2;
		f.add(new JButton("Submit"),gbc);
		
		
		f.setSize(400,300);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}