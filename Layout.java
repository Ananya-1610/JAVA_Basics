import javax.swing.*;
import java.awt.*;

class Layout{
	public static void main(String[]args){
		JFrame f = new JFrame("Flow Layout Example");
		
		f.setLayout(new FlowLayout());
		
		f.add(new JButton("One"));
		f.add(new JButton("Two"));
		f.add(new JButton("Three"));
		f.add(new JButton("Four"));
		
		f.setSize(400,300);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}