import javax.swing.*;
class TextArea{
	public static void main(String[]args){
		JFrame frame = new JFrame("TextArea");
		
		JTextArea area = new JTextArea("Share your feedback : ");
		frame.add(area);
		
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}