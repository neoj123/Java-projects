import java.util.Scanner;

public class Main1 {

	// description: outputs menu
	// parameters: none
	// return type: none
	public static void menu() {

		System.out.println("Welcome to SUPER DICE GAME");
		System.out.println(
				"In this game you will roll dice and you will win or lose points depending on the numbers on your dice.");

	}

	// description: takes user input and assigns it to a variable
	// parameters: none
	// return type: String
	public static String promptUser() {
		
		System.out.println("Please type 'Roll' to roll the dice");
		String userInput;
		Scanner sc = new Scanner(System.in);

		userInput = sc.nextLine();
		return userInput;

	}

	// description: generates 5 integers in between 1-6
	// parameters: int[]
	// return type: int[]
	public static int[] rollFiveDices(int[] a) {

		Scanner sc = new Scanner(System.in);

		int diceRoll;
		for (int i = 0; i < a.length; i++) {

			diceRoll = (int) Math.round(Math.random() * 5 + 1);

			a[i] = diceRoll;

		}

		return a;

	}

	public static int[] asd() {

		final int numDice = 5;
		int[] valDiceRolled = new int[numDice];
		int[] dice = rollFiveDices(valDiceRolled);

		String userInput = promptUser();

		if (userInput.equals("Roll") || userInput.equals("roll")) {

			System.out.println("The numbers you have rolled are: ");
			for (int i = 0; i < numDice; i++) {

				System.out.println(dice[i]);

			}

		}

		return dice;

	}

	public static void BOBBY() {

		int[] diceNums = asd();
		int numDuplicate = 1;
		int points = 10;

		for (int i = 0; i < diceNums.length; i++) {

			switch (diceNums[i]) {

			case 1:
				points = points - 5;

				break;

			case 2:
				points = points + 1;

				break;

			case 3:
				points = points - 1;

				break;

			case 4:
				points = points + 1;

				break;

			case 5:
				points = points - 1;

				break;

			default:
				points = points + 5;

				break;

			}

			for (int j = i + 1; j < diceNums.length; j++) {

				if (diceNums[i] == diceNums[j]) {

					numDuplicate++;

				}

			}

		}

		points = points * numDuplicate;
		System.out.println("The amount of points you have is now " + points);

	}

	public static void main(String[] args) {

		menu();
		while 
		BOBBY();

	}

}
