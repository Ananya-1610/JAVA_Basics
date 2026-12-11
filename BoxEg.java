import javax.swing.*;
public class BoxEg{
	public static void main(String[]args){
		JFrame f = new JFrame("Box Layout Eg");
		
		JPanel panel = new JPanel();
		
		panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
		panel.setLayout(new BoxLayout(panel,BoxLayout.X_AXIS));
		
		
		panel.add(new JButton("Button 1"));
		panel.add(new JButton("Button 2"));
		panel.add(new JButton("Button 3"));
		
		f.add(panel);f.setSize(300,300);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}