package Unit1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Counter {

	// Variable Declaration
	int counter = 100;
	private JFrame frame;
	private JTextField textField1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Counter window = new Counter();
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
	public Counter() {
		initialize();
		textField1.setText(Integer.toString(counter));
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JButton btn1 = new JButton("Counter");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				counter = counter - 1;
				textField1.setText(Integer.toString(counter));
				
			}
		});
		btn1.setBounds(151, 113, 89, 23);
		frame.getContentPane().add(btn1);

		textField1 = new JTextField();
		textField1.setBounds(154, 177, 86, 20);
		frame.getContentPane().add(textField1);
		textField1.setColumns(10);
	}

}
