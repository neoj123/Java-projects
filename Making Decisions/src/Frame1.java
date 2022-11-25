import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;

public class Frame1 {

	// variable declaration
	// final variables such as cost of labour, the amount of money that's for rent,
	// the cost per diameter of pizza, and tax
	final double LABOUR_COST = 0.75;
	final double PIZZA_SHOP_RENT = 0.99;
	final double INGREDIENT_COST = 0.50;
	final double TAX_RATE = 0.13;
	final int PIZZA_BRACKET1 = 15;
	final int PIZZA_BRACKET2 = 40;
	final String MSG_SMALL_PIZZA = "We are going to make you a cute little pizza!";
	final String MSG_MEDIUM_PIZZA = "This will be delicious!";
	final String MSG_BIG_PIZZA = "Whoa, big pizza! You might need a truck to get this home!";

	// variable for diameter of pizza
	int diameterPizza;

	// variables for final prices
	double subtotal;
	double taxAmount;
	double grandTotal;

	private JFrame frame;
	private JTextField diaOfPizza;
	private JLabel lblDiameter2;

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
		frame.getContentPane().setBackground(new Color(255, 228, 225));
		frame.setBounds(100, 100, 654, 480);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblDiameter = new JLabel("Please enter the diameter ");
		lblDiameter.setFont(new Font("Caladea", Font.ITALIC, 18));
		lblDiameter.setBounds(20, 201, 192, 14);
		frame.getContentPane().add(lblDiameter);

		JLabel lblSubtotalAmount = new JLabel("$0.00");
		lblSubtotalAmount.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblSubtotalAmount.setBounds(163, 322, 156, 14);
		frame.getContentPane().add(lblSubtotalAmount);

		JLabel lblTaxesAmount = new JLabel("$0.00");
		lblTaxesAmount.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblTaxesAmount.setBounds(163, 360, 156, 14);
		frame.getContentPane().add(lblTaxesAmount);

		JLabel lblGrandTotalAmount = new JLabel("$0.00");
		lblGrandTotalAmount.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblGrandTotalAmount.setBounds(163, 397, 166, 14);
		frame.getContentPane().add(lblGrandTotalAmount);

		JLabel lblFunResponse = new JLabel("");
		lblFunResponse.setFont(new Font("Caladea", Font.ITALIC, 15));
		lblFunResponse.setHorizontalAlignment(SwingConstants.CENTER);
		lblFunResponse.setBounds(244, 375, 372, 23);
		frame.getContentPane().add(lblFunResponse);

		JButton btnCalculatePrice = new JButton("Calculate Price");
		btnCalculatePrice.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				try {
					// Get input from text fields
					diameterPizza = Integer.parseInt(diaOfPizza.getText());

					// processing subtotal
					subtotal = LABOUR_COST + PIZZA_SHOP_RENT + INGREDIENT_COST * diameterPizza;

					// processing for tax amount
					taxAmount = subtotal * TAX_RATE;

					// processing grand total
					grandTotal = subtotal + taxAmount;

					// output
					lblSubtotalAmount.setText(String.format("$" + "%.2f", subtotal));
					lblTaxesAmount.setText(String.format("$" + "%.2f", taxAmount));
					lblGrandTotalAmount.setText(String.format("$" + "%.2f", grandTotal));

					// 1 cm to 15 cm
					if (diameterPizza <= PIZZA_BRACKET1 && diameterPizza >= 1) {

						lblFunResponse.setText(String.valueOf(MSG_SMALL_PIZZA));

					}

					// greater than 15 cm but less than 40 cm
					else if (diameterPizza <= PIZZA_BRACKET2 && diameterPizza > PIZZA_BRACKET1) {

						lblFunResponse.setText(String.valueOf(MSG_MEDIUM_PIZZA));

					}

					// greater than 40 cm
					if (diameterPizza > PIZZA_BRACKET2) {

						lblFunResponse.setText(String.valueOf(MSG_BIG_PIZZA));

					}

				} catch (Exception fubar) {

					JOptionPane.showMessageDialog(null, "Please Enter An Appropriate Diameter");

				}
			}
		});
		btnCalculatePrice.setFont(new Font("Caladea", Font.ITALIC, 17));
		btnCalculatePrice.setBounds(47, 275, 146, 23);
		frame.getContentPane().add(btnCalculatePrice);

		JLabel lblSubtotal = new JLabel("Subtotal:");
		lblSubtotal.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblSubtotal.setBounds(36, 322, 72, 14);
		frame.getContentPane().add(lblSubtotal);

		diaOfPizza = new JTextField();
		diaOfPizza.setHorizontalAlignment(SwingConstants.CENTER);
		diaOfPizza.setFont(new Font("Caladea", Font.ITALIC, 16));
		diaOfPizza.setBounds(222, 214, 34, 20);
		frame.getContentPane().add(diaOfPizza);
		diaOfPizza.setColumns(10);

		JLabel lblBusinessName = new JLabel("Neo's Pizzaria");
		lblBusinessName.setFont(new Font("Caladea", Font.ITALIC, 48));
		lblBusinessName.setForeground(new Color(0, 0, 0));
		lblBusinessName.setHorizontalAlignment(SwingConstants.CENTER);
		lblBusinessName.setBounds(231, 28, 385, 57);
		frame.getContentPane().add(lblBusinessName);

		JLabel lblIntro1 = new JLabel("Enter the diameter of the pizza");
		lblIntro1.setFont(new Font("Caladea", Font.ITALIC, 18));
		lblIntro1.setBounds(301, 96, 228, 23);
		frame.getContentPane().add(lblIntro1);

		JLabel lblNewLabel_14 = new JLabel("");
		lblNewLabel_14.setIcon(new ImageIcon("C:\\Users\\s453085\\Pictures\\09JPPIZZA2-superJumbo-v3 (2).jpg"));
		lblNewLabel_14.setBounds(10, 8, 250, 182);
		frame.getContentPane().add(lblNewLabel_14);

		JLabel lblGrandTotal = new JLabel("Grand Total:");
		lblGrandTotal.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblGrandTotal.setBounds(36, 397, 97, 14);
		frame.getContentPane().add(lblGrandTotal);

		JLabel lblTaxes = new JLabel("Taxes:");
		lblTaxes.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblTaxes.setBounds(36, 360, 86, 14);
		frame.getContentPane().add(lblTaxes);

		JLabel lblIntro2 = new JLabel("you would like to purchase");
		lblIntro2.setFont(new Font("Caladea", Font.ITALIC, 18));
		lblIntro2.setBounds(315, 130, 205, 23);
		frame.getContentPane().add(lblIntro2);

		lblDiameter2 = new JLabel("of your pizza (cm):");
		lblDiameter2.setFont(new Font("Caladea", Font.ITALIC, 18));
		lblDiameter2.setBounds(53, 229, 140, 23);
		frame.getContentPane().add(lblDiameter2);

		JLabel lblNewLabel_14_1 = new JLabel("");
		lblNewLabel_14_1.setIcon(new ImageIcon("C:\\Users\\s453085\\Pictures\\1480726846378 (1).jpeg"));
		lblNewLabel_14_1.setBounds(287, 186, 301, 163);
		frame.getContentPane().add(lblNewLabel_14_1);

	}
}
