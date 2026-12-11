import javax.swing.*;
class RadioButton{
	public static void main(String[]args){
		JFrame frame = new JFrame("CheckBox");
		
		JRadioButton male = new JRadioButton("Male");
		JRadioButton female = new JRadioButton("Female");
		
		ButtonGroup group = new ButtonGroup();
		group.add(male);
		group.add(female);
		
		frame.setLayout(new java.awt.GridLayout());
		
		
		frame.add(male);
		frame.add(female);
		
		
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}