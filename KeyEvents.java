import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class KeyEvents extends JFrame implements KeyListener{
	
	JLabel label;
	
	KeyEvents(){
		label = new JLabel("PRESS A KEY");
		add(label);
		
		addKeyListener(this);
		
		setLayout(new FlowLayout());
		setSize(300,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setFocusable(true);
		setVisible(true);
	}
	public void keyPressed(KeyEvent e){
		label.setText("Key Pressed "+e.getKeyChar());
	}
	public void keyReleased(KeyEvent e){
		label.setText("Key Released ");
	}
	public void keyTyped(KeyEvent e){
		
	}
	public static void main(String[]args){
		new KeyEvents();
	}
}
