import java.awt.EventQueue;

import javax.swing.JFrame;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Frame1 {

	private JFrame frame;
	private JTextField liTextField1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Frame1 window = new Frame1();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Frame1() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 810, 541);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		liTextField1 = new JTextField();
		liTextField1.setText(" ");
		liTextField1.setBounds(239, 179, 86, 20);
		frame.getContentPane().add(liTextField1);
		liTextField1.setColumns(10);
		
		JButton liButton1 = new JButton("Click Me!");
		liButton1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				// CODE FOR BUTTON GOES HERE
				// Double click the button in Window Builder
				// to get here!
				
				//System.out.println("Hello World!");
				
				liTextField1.setText("Hello World!");
				
			}
		});
		liButton1.setBounds(111, 17, 332, 136);
		frame.getContentPane().add(liButton1);
	}
}
