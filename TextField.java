import javax.swing.*;
class TextField{
	public static void main(String[]args){
		JFrame frame = new JFrame("TextField");
		
		JTextField text = new JTextField("Enter Name : ");
		frame.add(text);
		
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}