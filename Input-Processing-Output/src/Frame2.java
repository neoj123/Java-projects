import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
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

public class Frame2 {

	private JFrame frame;
	private JTextField amountJasmine;
	private JTextField amountBrown;
	private JTextField amountSticky;
	private JTextField amountBasmati;
	private JTextField amountCarnaroli;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Frame2 window = new Frame2();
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
	public Frame2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(255, 255, 204));
		frame.setBounds(100, 100, 654, 480);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblJasmine = new JLabel("Jasmine Rice ($7.19)");
		lblJasmine.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblJasmine.setBounds(53, 220, 151, 14);
		frame.getContentPane().add(lblJasmine);

		JLabel lblBrown = new JLabel("Brown Rice\r\n ($6.99)");
		lblBrown.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblBrown.setBounds(53, 261, 151, 14);
		frame.getContentPane().add(lblBrown);

		JLabel lblSticky = new JLabel("Sticky Rice ($7.99)");
		lblSticky.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblSticky.setBounds(53, 302, 151, 14);
		frame.getContentPane().add(lblSticky);

		JLabel lblBasmati = new JLabel("Basmati Rice ($7.19)");
		lblBasmati.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblBasmati.setBounds(53, 343, 151, 14);
		frame.getContentPane().add(lblBasmati);

		JLabel lblCarnaroli = new JLabel("Carnaroli Rice ($6.49)");
		lblCarnaroli.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblCarnaroli.setBounds(53, 384, 151, 14);
		frame.getContentPane().add(lblCarnaroli);

		JLabel lblSubtotalAmount = new JLabel("$0.00");
		lblSubtotalAmount.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblSubtotalAmount.setBounds(472, 251, 156, 14);
		frame.getContentPane().add(lblSubtotalAmount);

		JLabel lblTaxesAmount = new JLabel("$0.00");
		lblTaxesAmount.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblTaxesAmount.setBounds(472, 302, 156, 14);
		frame.getContentPane().add(lblTaxesAmount);

		JLabel lblGrandTotalAmount = new JLabel("$0.00");
		lblGrandTotalAmount.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblGrandTotalAmount.setBounds(472, 357, 166, 14);
		frame.getContentPane().add(lblGrandTotalAmount);

		JButton btnCalculatePrice = new JButton("Calculate Price");
		btnCalculatePrice.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				// variable declaration
				// final variables such as tax and price of bags of rice
				final double TAX_RATES = 0.13;
				final double JASMINE_PRICE = 7.19;
				final double BROWN_PRICE = 6.99;
				final double STICKY_PRICE = 7.99;
				final double BASMATI_PRICE = 7.99;
				final double CARNAROLI_PRICE = 7.19;

				// variables for amount of bags of rice
				int bagJasmine;
				int bagBrown;
				int bagSticky;
				int bagBasmati;
				int bagCarnaroli;

				// variables for final prices
				double subtotal;
				double taxAmount;
				double grandTotal;

				// Get input from text fields
				bagJasmine = Integer.parseInt(amountJasmine.getText());
				bagBrown = Integer.parseInt(amountBrown.getText());
				bagSticky = Integer.parseInt(amountSticky.getText());
				bagBasmati = Integer.parseInt(amountBasmati.getText());
				bagCarnaroli = Integer.parseInt(amountCarnaroli.getText());

				// processing subtotal
				subtotal = JASMINE_PRICE * bagJasmine + BROWN_PRICE * bagBrown + STICKY_PRICE * bagSticky
						+ BASMATI_PRICE * bagBasmati + CARNAROLI_PRICE * bagCarnaroli;
				
				// processing for tax amount
				taxAmount = subtotal * TAX_RATES;
				taxAmount = taxAmount * 100;
				taxAmount = Math.round(taxAmount);
				taxAmount = taxAmount / 100;
				
				// processing grand total
				grandTotal = subtotal + taxAmount;
				grandTotal = grandTotal * 100;
				grandTotal = Math.round(grandTotal);
				grandTotal = grandTotal / 100;

				// output
				lblSubtotalAmount.setText(String.format("$" + "%.2f", subtotal));
				lblTaxesAmount.setText(String.format("$" + "%.2f", taxAmount));
				lblGrandTotalAmount.setText(String.format("$" + "%.2f", grandTotal));

			}
		});
		btnCalculatePrice.setFont(new Font("Caladea", Font.ITALIC, 16));
		btnCalculatePrice.setBounds(363, 198, 139, 23);
		frame.getContentPane().add(btnCalculatePrice);

		JLabel lblSubtotal = new JLabel("Subtotal:");
		lblSubtotal.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblSubtotal.setBounds(344, 251, 72, 14);
		frame.getContentPane().add(lblSubtotal);

		amountJasmine = new JTextField();
		amountJasmine.setHorizontalAlignment(SwingConstants.CENTER);
		amountJasmine.setText("0");
		amountJasmine.setFont(new Font("Caladea", Font.ITALIC, 16));
		amountJasmine.setBounds(228, 217, 34, 20);
		frame.getContentPane().add(amountJasmine);
		amountJasmine.setColumns(10);

		amountBrown = new JTextField();
		amountBrown.setHorizontalAlignment(SwingConstants.CENTER);
		amountBrown.setText("0");
		amountBrown.setFont(new Font("Caladea", Font.ITALIC, 16));
		amountBrown.setBounds(228, 258, 34, 20);
		frame.getContentPane().add(amountBrown);
		amountBrown.setColumns(10);

		amountSticky = new JTextField();
		amountSticky.setText("0");
		amountSticky.setHorizontalAlignment(SwingConstants.CENTER);
		amountSticky.setFont(new Font("Caladea", Font.ITALIC, 16));
		amountSticky.setBounds(228, 299, 34, 20);
		frame.getContentPane().add(amountSticky);
		amountSticky.setColumns(10);

		amountBasmati = new JTextField();
		amountBasmati.setHorizontalAlignment(SwingConstants.CENTER);
		amountBasmati.setText("0");
		amountBasmati.setFont(new Font("Caladea", Font.ITALIC, 16));
		amountBasmati.setBounds(228, 340, 34, 20);
		frame.getContentPane().add(amountBasmati);
		amountBasmati.setColumns(10);

		amountCarnaroli = new JTextField();
		amountCarnaroli.setHorizontalAlignment(SwingConstants.CENTER);
		amountCarnaroli.setText("0");
		amountCarnaroli.setFont(new Font("Caladea", Font.ITALIC, 16));
		amountCarnaroli.setBounds(228, 381, 34, 20);
		frame.getContentPane().add(amountCarnaroli);
		amountCarnaroli.setColumns(10);

		JLabel lblBusinessName = new JLabel("Neo's Rice");
		lblBusinessName.setFont(new Font("Caladea", Font.ITALIC, 48));
		lblBusinessName.setForeground(new Color(0, 0, 0));
		lblBusinessName.setHorizontalAlignment(SwingConstants.CENTER);
		lblBusinessName.setBounds(294, 28, 257, 57);
		frame.getContentPane().add(lblBusinessName);

		JLabel lblIntro1 = new JLabel("Enter the number of 8 kg bags of rice you would");
		lblIntro1.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblIntro1.setBounds(245, 96, 351, 23);
		frame.getContentPane().add(lblIntro1);

		JLabel lblIntro2 = new JLabel("like to purchase and click Calculate Price");
		lblIntro2.setFont(new Font("Caladea", Font.ITALIC, 17));
		lblIntro2.setBounds(277, 130, 292, 14);
		frame.getContentPane().add(lblIntro2);

		JLabel lblNewLabel_14 = new JLabel("");
		lblNewLabel_14.setIcon(new ImageIcon("C:\\Users\\s453085\\Pictures\\rice_bag_picture.png"));
		lblNewLabel_14.setBounds(43, 3, 208, 210);
		frame.getContentPane().add(lblNewLabel_14);

		JLabel lblGrandTotal = new JLabel("Grand Total:");
		lblGrandTotal.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblGrandTotal.setBounds(344, 357, 97, 14);
		frame.getContentPane().add(lblGrandTotal);

		JLabel lblTaxes = new JLabel("Taxes:");
		lblTaxes.setFont(new Font("Caladea", Font.ITALIC, 16));
		lblTaxes.setBounds(344, 304, 86, 14);
		frame.getContentPane().add(lblTaxes);

	}
}
