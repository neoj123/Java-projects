import java.awt.EventQueue;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Frame1 {

	private JFrame frmSimpleCalculator;
	private JTextField textField1;
	private JTextField textField2;
	private JTextField textField3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Frame1 window = new Frame1();
					window.frmSimpleCalculator.setVisible(true);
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
		frmSimpleCalculator = new JFrame();
		frmSimpleCalculator.setTitle("Simple Calculator ");
		frmSimpleCalculator.setBounds(100, 100, 450, 300);
		frmSimpleCalculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSimpleCalculator.getContentPane().setLayout(null);
		
		textField1 = new JTextField();
		textField1.setBounds(160, 67, 86, 20);
		frmSimpleCalculator.getContentPane().add(textField1);
		textField1.setColumns(10);
		
		textField2 = new JTextField();
		textField2.setBounds(160, 98, 86, 20);
		frmSimpleCalculator.getContentPane().add(textField2);
		textField2.setColumns(10);
		
		textField3 = new JTextField();
		textField3.setBounds(160, 129, 86, 20);
		frmSimpleCalculator.getContentPane().add(textField3);
		textField3.setColumns(10);
		
		JButton btn1 = new JButton("Add");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				// Button name goes here (indented)
				
				// Variable Declaration
				int num1;
				int num2;
				int ans;
				
				// Get input from text fields 
				num1 = Integer.parseInt(textField1.getText());
				
				try {
			          num1 = Integer.parseInt(textField1.getText());
			          

			    } 
				
				catch (Exception w) {
			    	   
					JOptionPane.showMessageDialog(null);			          
			    }
			          
				// num2
				
				num2 = Integer.parseInt(textField2.getText());
				
				try {
			          num2 = Integer.parseInt(textField2.getText());
			          

			       } catch (Exception w) {
			    	   
			          textField2.setText("Error: You must enter an integer");
			          
			       }
				
				// Processing
				ans = num1 + num2;
				
				// Output answer
				textField3.setText(Integer.toString(ans));
				
			}
		});
		btn1.setBounds(157, 189, 89, 23);
		frmSimpleCalculator.getContentPane().add(btn1);
		
		JLabel lbl1 = new JLabel("First Number");
		lbl1.setBounds(64, 70, 66, 14);
		frmSimpleCalculator.getContentPane().add(lbl1);
		
		JLabel lbl2 = new JLabel("Second Number");
		lbl2.setBounds(64, 101, 76, 14);
		frmSimpleCalculator.getContentPane().add(lbl2);
		
		JLabel lbl3 = new JLabel("Answer");
		lbl3.setBounds(64, 132, 46, 14);
		frmSimpleCalculator.getContentPane().add(lbl3);
	}
}
