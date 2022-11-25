package Unit1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TryCatchGUI {

	// Variable Declarations
	int userInput = 0;
	private JFrame frame;
	private JTextField textField1;
	private JTextField textField2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TryCatchGUI window = new TryCatchGUI();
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
	public TryCatchGUI() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JButton btn1 = new JButton("Click me!");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				// Button code goes here

				try {

					userInput = Integer.parseInt(textField1.getText());
					textField2.setText(Integer.toString(userInput));

				} catch (Exception e2) {

					JOptionPane.showMessageDialog(null, "WRITE ANYTHING YOU WANT HERE");
					
				}
			}

		});
		btn1.setBounds(160, 33, 89, 23);
		frame.getContentPane().add(btn1);

		textField1 = new JTextField();
		textField1.setBounds(163, 77, 86, 20);
		frame.getContentPane().add(textField1);
		textField1.setColumns(10);

		textField2 = new JTextField();
		textField2.setBounds(163, 123, 86, 20);
		frame.getContentPane().add(textField2);
		textField2.setColumns(10);

		JLabel lbl1 = new JLabel("Enter an integer");
		lbl1.setBounds(35, 80, 89, 14);
		frame.getContentPane().add(lbl1);

		JLabel lbl2 = new JLabel("You entered...");
		lbl2.setBounds(35, 126, 89, 14);
		frame.getContentPane().add(lbl2);
		
		JButton btn2 = new JButton("Clear");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				// Clear button goes here
				
				textField1.setText("");
				textField2.setText("");

			}
		});
		btn2.setBounds(160, 181, 89, 23);
		frame.getContentPane().add(btn2);
		
		JButton btn3 = new JButton("Exit");
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				// Exit Button Code goes here...
				
				System.exit(0);
			}
		});
		btn3.setBounds(160, 227, 89, 23);
		frame.getContentPane().add(btn3);
	}
}
