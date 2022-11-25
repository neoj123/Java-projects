import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.text.Format;
import java.awt.event.ActionEvent;

public class Frame1 {

	// Variable Declaration
	int totalRolls = 0;
	int totalCorrect = 0;
	int totalIncorrect = 0;
	int userGuess;
	int diceRoll;
	double percCorrect = 0;
	final int MAX_VALUE_DICE = 6;
	final int MIN_VALUE_DICE = 1;

	private JFrame frame;
	private JTextField textUserGuess;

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
		frame.setBounds(100, 100, 558, 383);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblTitle = new JLabel("Dice Guesser");
		lblTitle.setBounds(183, 21, 163, 30);
		lblTitle.setForeground(Color.BLUE);
		lblTitle.setFont(new Font("Tahoma", Font.PLAIN, 28));
		frame.getContentPane().add(lblTitle);

		JLabel lblIntro1 = new JLabel("Enter a number between 1 and 6");
		lblIntro1.setBounds(163, 78, 183, 14);
		frame.getContentPane().add(lblIntro1);

		JLabel lblIntro2 = new JLabel("and click roll to roll the dice");
		lblIntro2.setBounds(163, 103, 163, 14);
		frame.getContentPane().add(lblIntro2);

		JLabel lblUserGuess = new JLabel("User Guess");
		lblUserGuess.setBounds(63, 143, 89, 14);
		frame.getContentPane().add(lblUserGuess);

		JLabel lblDiceRoll = new JLabel("DICE ROLL");
		lblDiceRoll.setBounds(393, 143, 89, 14);
		frame.getContentPane().add(lblDiceRoll);

		JLabel lblNumberRolls = new JLabel("0");
		lblNumberRolls.setBounds(408, 223, 46, 14);
		frame.getContentPane().add(lblNumberRolls);

		JLabel lblCorrectGuesses = new JLabel("0");
		lblCorrectGuesses.setBounds(408, 248, 46, 14);
		frame.getContentPane().add(lblCorrectGuesses);

		JLabel lblIncorrectGuesses = new JLabel("0");
		lblIncorrectGuesses.setBounds(408, 273, 46, 14);
		frame.getContentPane().add(lblIncorrectGuesses);

		JLabel lblPercCorrect = new JLabel("0");
		lblPercCorrect.setBounds(408, 298, 46, 14);
		frame.getContentPane().add(lblPercCorrect);

		JLabel lblNumOnDice = new JLabel("");
		lblNumOnDice.setBounds(418, 173, 36, 14);
		frame.getContentPane().add(lblNumOnDice);

		JButton btnRollDice = new JButton("Roll");
		btnRollDice.setBounds(211, 135, 89, 23);
		btnRollDice.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				// try and catch to catch any errors and then show a option pane to the user to enter a number between 1 and 6
				try {

					// random and rounding so it only shows integer of 1 through 6
					diceRoll = (int) Math.round(Math.random() * 5 + 1);
					lblNumOnDice.setText(String.valueOf(diceRoll));

					// input to get user's guess
					userGuess = Integer.parseInt(textUserGuess.getText());

					totalRolls = totalRolls + 1; // counter to add one every roll

					// user can only enter a number in between 1 and 6, or it will show an error
					// processing
					if (userGuess > MAX_VALUE_DICE || userGuess < MIN_VALUE_DICE) {

						JOptionPane.showMessageDialog(null, "Please enter a number in between 1 and 6");

					}

					if (userGuess == diceRoll) {

						totalCorrect = totalCorrect + 1; // if answer is correct, add one to totalCorrect

					}

					else {
						
						totalIncorrect = totalIncorrect + 1; // if answer is incorrect, add one to totalIncorrect
						
					}

					percCorrect = ((double) totalCorrect / (double) totalRolls) * 100; // calculate percentage of correct guesses

					// output
					lblNumberRolls.setText(String.valueOf(totalRolls));
					lblCorrectGuesses.setText(String.valueOf(totalCorrect));
					lblIncorrectGuesses.setText(String.valueOf(totalIncorrect));
					lblPercCorrect.setText(String.format("%.2f", percCorrect));

				}

				// user can only enter a number in between 1 and 6, or it will show an error 
				catch (Exception fubar) {

					JOptionPane.showMessageDialog(null, "Please enter a number in between 1 and 6");

				}

			}
		});
		frame.getContentPane().add(btnRollDice);

		textUserGuess = new JTextField();
		textUserGuess.setBounds(52, 167, 86, 20);
		frame.getContentPane().add(textUserGuess);
		textUserGuess.setColumns(10);

		JLabel lblGuideRolls = new JLabel("Number of Rolls:");
		lblGuideRolls.setBounds(104, 223, 128, 14);
		frame.getContentPane().add(lblGuideRolls);

		JLabel lblGuideCorrectGuesses = new JLabel("Number of Correct Guesses:");
		lblGuideCorrectGuesses.setBounds(104, 248, 175, 14);
		frame.getContentPane().add(lblGuideCorrectGuesses);

		JLabel lblGuideIncorrectGuesses = new JLabel("Number of Incorrect Guesses:");
		lblGuideIncorrectGuesses.setBounds(104, 273, 175, 14);
		frame.getContentPane().add(lblGuideIncorrectGuesses);

		JLabel lblGuidePercentage = new JLabel("Percentage of Correct Guesses:");
		lblGuidePercentage.setBounds(104, 298, 196, 14);
		frame.getContentPane().add(lblGuidePercentage);

	}
}
