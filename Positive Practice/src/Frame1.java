import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class Frame1 {

	// Variable declaration
	int quoteNum;
	final String quote1 = "“We cannot solve problems with the kind of thinking we employed when we came up with them.” — Albert Einstein";
	final String quote2 = "“Learn as if you will live forever, live like you will die tomorrow.” — Mahatma Gandhi";
	final String quote3 = "“When you change your thoughts, remember to also change your world.”—Norman Vincent Peale";
	final String quote4 = "“It is better to fail in originality than to succeed in imitation.” — Herman Melville";
	final String quote5 = "“The road to success and the road to failure are almost exactly the same.” — Colin R. Davis";
	final String quote6 = "“Don’t let yesterday take up too much of today.” — Will Rogers";
	final String quote7 = "“To know how much there is to know is the beginning of learning to live.” —Dorothy West";
	final String quote8 = "“He who conquers himself is the mightiest warrior.” — Confucius";

	private JFrame frame;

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
		frame.setBounds(100, 100, 641, 297);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblTitle = new JLabel("Positive Practice!");
		lblTitle.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblTitle.setBounds(236, 23, 127, 14);
		frame.getContentPane().add(lblTitle);

		JLabel lblInstructions = new JLabel("Click the generate quote button to be inspired!");
		lblInstructions.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblInstructions.setBounds(161, 79, 285, 25);
		frame.getContentPane().add(lblInstructions);

		JLabel lblQuote = new JLabel("");
		lblQuote.setHorizontalAlignment(SwingConstants.CENTER);
		lblQuote.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblQuote.setBounds(0, 181, 625, 31);
		frame.getContentPane().add(lblQuote);

		// input
		JButton btnGenerate = new JButton("Generate Quote");
		btnGenerate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				// processing
				quoteNum = (int) Math.round(Math.random() * 7 + 1); // Math.random to generate a number in between 1 and 8
				switch (quoteNum) { // using switch to differentiate between each number and display the 
									// appropriate code

				// output
				case 1:
					lblQuote.setText(quote1);
					break;
				case 2:
					lblQuote.setText(quote2);
					break;
				case 3:
					lblQuote.setText(quote3);
					break;
				case 4:
					lblQuote.setText(quote4);
					break;
				case 5:
					lblQuote.setText(quote5);
					break;
				case 6:
					lblQuote.setText(quote6);
					break;
				case 7:
					lblQuote.setText(quote7);
					break;
				default:
					lblQuote.setText(quote8);
					break;

				}

			}
		});
		btnGenerate.setBounds(218, 119, 167, 39);
		frame.getContentPane().add(btnGenerate);

	}
}
