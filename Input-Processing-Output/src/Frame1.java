import java.awt.EventQueue;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;

public class Frame1 {

	private JFrame frmSimpleCalculator;
	private JTextField textField1;
	private JTextField textField2;
	private JTextField textField3;
	private JTextField textField4;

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
		frmSimpleCalculator.setTitle("Neo Li");
		frmSimpleCalculator.setBounds(100, 100, 390, 397);
		frmSimpleCalculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSimpleCalculator.getContentPane().setLayout(null);

		textField1 = new JTextField();
		textField1.setHorizontalAlignment(SwingConstants.CENTER);
		textField1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		textField1.setBounds(226, 93, 26, 20);
		frmSimpleCalculator.getContentPane().add(textField1);
		textField1.setColumns(10);

		textField2 = new JTextField();
		textField2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		textField2.setHorizontalAlignment(SwingConstants.CENTER);
		textField2.setBounds(226, 133, 26, 20);
		frmSimpleCalculator.getContentPane().add(textField2);
		textField2.setColumns(10);

		textField3 = new JTextField();
		textField3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		textField3.setHorizontalAlignment(SwingConstants.CENTER);
		textField3.setBounds(226, 173, 26, 20);
		frmSimpleCalculator.getContentPane().add(textField3);
		textField3.setColumns(10);

		JLabel lblAverage = new JLabel("Average");
		lblAverage.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblAverage.setHorizontalAlignment(SwingConstants.CENTER);
		lblAverage.setBounds(161, 294, 48, 42);
		frmSimpleCalculator.getContentPane().add(lblAverage);

		JButton btn1 = new JButton("Calculate Average");
		btn1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				// Variable Declaration
				double mark1;
				double mark2;
				double mark3;
				double mark4;
				double avg;

				// Get input from text fields
				mark1 = Double.parseDouble(textField1.getText());
				mark2 = Double.parseDouble(textField2.getText());
				mark3 = Double.parseDouble(textField3.getText());
				mark4 = Double.parseDouble(textField4.getText());

				// Arithmetic operations to get average and round it to one decimal place
				avg = mark1 + mark2 + mark3 + mark4;
				avg = avg / 4;
				avg = avg * 10;
				avg = Math.round(avg);
				avg = avg / 10;

				// Output average
				lblAverage.setText(String.valueOf(avg));

			}
		});
		btn1.setBounds(111, 260, 145, 23);
		frmSimpleCalculator.getContentPane().add(btn1);

		JLabel lblCourse1 = new JLabel("Course Mark 1:");
		lblCourse1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblCourse1.setBounds(103, 96, 88, 14);
		frmSimpleCalculator.getContentPane().add(lblCourse1);

		JLabel lblCourse2 = new JLabel("Course Mark 2:");
		lblCourse2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblCourse2.setBounds(103, 136, 88, 14);
		frmSimpleCalculator.getContentPane().add(lblCourse2);

		JLabel lblCourse4 = new JLabel("Course Mark 4:");
		lblCourse4.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblCourse4.setBounds(103, 216, 88, 14);
		frmSimpleCalculator.getContentPane().add(lblCourse4);

		JLabel lblTitle = new JLabel("Course Mark Average Calculator");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTitle.setForeground(new Color(255, 0, 0));
		lblTitle.setBounds(78, 11, 221, 14);
		frmSimpleCalculator.getContentPane().add(lblTitle);

		JLabel lblCourse3 = new JLabel("Course Mark 3:");
		lblCourse3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblCourse3.setBounds(103, 176, 88, 14);
		frmSimpleCalculator.getContentPane().add(lblCourse3);

		JLabel lblNewLabel = new JLabel("Enter in your marks for your four courses");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(20, 36, 332, 20);
		frmSimpleCalculator.getContentPane().add(lblNewLabel);

		textField4 = new JTextField();
		textField4.setFont(new Font("Tahoma", Font.PLAIN, 13));
		textField4.setHorizontalAlignment(SwingConstants.CENTER);
		textField4.setColumns(10);
		textField4.setBounds(226, 213, 26, 20);
		frmSimpleCalculator.getContentPane().add(textField4);

		JLabel lblAndClickCalculate = new JLabel("and click Calculate Average");
		lblAndClickCalculate.setHorizontalAlignment(SwingConstants.CENTER);
		lblAndClickCalculate.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblAndClickCalculate.setBounds(20, 55, 332, 20);
		frmSimpleCalculator.getContentPane().add(lblAndClickCalculate);
	}
}
