import javax.swing.*;
class CheckBox{
	public static void main(String[]args){
		JFrame frame = new JFrame("CheckBox");
		
		JCheckBox java = new JCheckBox("JAVA");
		JCheckBox python = new JCheckBox("PYTHON");
		JCheckBox C = new JCheckBox("C++");
		
		//frame.setLayout(new java.awt.FlowLayout());
		frame.setLayout(new java.awt.GridLayout());
		//frame.setLayout(new java.awt.CardLayout());
		
		
		frame.add(java);
		frame.add(python);
		frame.add(C);
		
		
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}