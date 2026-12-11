import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Mousedemo extends JFrame implements MouseListener{
	
	JLabel label;
	
	Mousedemo(){
		label = new JLabel("Use the mouse");
		add(label);
		
		label.addMouseListener(this);
		
		setLayout(new FlowLayout());
		setSize(300,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setFocusable(true);
		setVisible(true);
	}
	public void mousePressed(MouseEvent e){
		label.setText("Mouse Pressed ");
	}
	public void mouseReleased(MouseEvent e){
		label.setText("Mouse Released ");
	}
	public void mouseEntered(MouseEvent e){
		label.setText("Mouse Entered ");
	}
	public void mouseExited(MouseEvent e){
		label.setText("Mouse Exited ");
	}
	public void mouseClicked(MouseEvent e){
		label.setText("Mouse Clicked ");
	}
	public static void main(String[]args){
		new Mousedemo();
	}
}
