import java.util.Scanner;
import java.lang.Math;

class Main2 {

	public static void main(String[] args) {

		// Variable Declaration
		Scanner sc = new Scanner(System.in);
		final int SQUARED = 2;
		final int CUBED = 3;

		// keep repeating program
		while (true) {
			System.out.println("Welcome to Cubes and Squares and Powers");

			// Outputting menu
			System.out.println("Please enter your choice:");
			System.out.println("1. Find the value of a number squared");
			System.out.println("2. Find the value of a number cubed");
			System.out.println("3. Find the value of a number, to any power");
			System.out.println("4. Exit");

			int userChoice = sc.nextInt(); // input

			// Utilizing switch
			switch (userChoice) {

			case 1:
				System.out.println("What number do you want to sqaure?");
				int userNum1 = sc.nextInt(); // input
				System.out.println("The final answer is " + Math.pow(userNum1, SQUARED) + "\n"); // processing
				break;

			case 2:
				System.out.println("What number do you want to sqaure?");
				int userNum2 = sc.nextInt(); // input
				System.out.println("The final answer is " + Math.pow(userNum2, CUBED) + "\n"); // processing
				break;

			case 3:
				System.out.println("What is the base?");
				int userNum3 = sc.nextInt(); // input
				System.out.println("What is the power?");
				int userPower = sc.nextInt(); // input

				for (int i = 0; i < userPower; i++) {

					userNum3 = 1 * userNum3;

				}

				System.out.println("The final answer is " + Math.pow(userNum3, userPower) + "\n"); // processing
				break;

			// Exits
			default:
				System.out.println("Exiting program..."); // output
				System.exit(0);
				break;

			}
		}
	}
}