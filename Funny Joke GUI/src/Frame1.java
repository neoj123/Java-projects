import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;

public class Frame1 {

	private JFrame frmNeoLi;
	private JTextField textField1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Frame1 window = new Frame1();
					window.frmNeoLi.setVisible(true);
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
		frmNeoLi = new JFrame();
		frmNeoLi.setTitle("Neo Li");
		frmNeoLi.setBounds(100, 100, 596, 238);
		frmNeoLi.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmNeoLi.getContentPane().setLayout(null);
		
		textField1 = new JTextField();
		textField1.setText(" ");
		textField1.setBounds(248, 83, 86, 30);
		frmNeoLi.getContentPane().add(textField1);
		textField1.setColumns(10);
		
		JButton button1 = new JButton("What do you call a pig that does karate?");
		button1.setFont(new Font("Tahoma", Font.PLAIN, 11));
		button1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				// CODE FOR BUTTON GOES HERE
				// Double click the button in Window Builder
				// to get here!
				
				//System.out.println("Hello World!");
				
				textField1.setText("A pork chop.");
				
			}
		});
		button1.setBounds(122, 32, 332, 30);
		frmNeoLi.getContentPane().add(button1);
	}
}
