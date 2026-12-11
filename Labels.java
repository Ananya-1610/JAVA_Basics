import javax.swing.*;
class Labels{
	public static void main(String[]args){
		JFrame frame = new JFrame("Aum Sri Sai Ram");
		
		JLabel label = new JLabel("Labels inserted");
		frame.add(label);
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}