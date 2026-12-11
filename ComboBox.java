import javax.swing.*;
class ComboBox{
	public static void main(String[]args){
		JFrame frame = new JFrame("ComboBox");
		String[] courses = {"JAVA","Python","C++","PHP"};
		JComboBox<String> combo = new JComboBox<>(courses);
		frame.add(combo);
		frame.setSize(400,300);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}