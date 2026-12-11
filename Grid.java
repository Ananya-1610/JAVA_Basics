import javax.swing.*;
import java.awt.*;

class Grid{
	public static void main(String[]args){
		JFrame f = new JFrame("Grid Layout Example");
		
		f.setLayout(new GridLayout(3,3));
		
		for(int i=1;i<=9;i++){
			f.add(new JButton("	"+i));
		}
	
		f.setSize(400,300);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}