import java.util.Scanner;

public class Main1 {

	// the wait command to make everything feel nicer
	static void Wait(double seconds) throws InterruptedException {
		seconds = seconds * 1000; // uses sleep command whilst using a double variable.
		Thread.sleep((long) seconds); // uses thread.sleep to wait seconds before continuing
	}

	public static void main(String[] args) throws InterruptedException {

		// Variable Declaration
		Scanner sc = new Scanner(System.in);
		String userChoice = "";

		// Output introduction
		System.out.println("Hello, welcome to choose your own adventure.");
		Wait(1.5);
		System.out.println("You will be given a choice to go left or right, please choose by entering L or R");
		Wait(1.5);
		System.out.println("Beginning...");
		Wait(1.5);
		System.out.println("You are entering the Maze of Difficult Decisions.");
		Wait(2.0);

		// Input when user gives in choice for turn
		System.out.println("Will you take a left (L) or a right (R)?");
		userChoice = sc.nextLine(); // taking in left or right

		if (userChoice.equals("L")) {

			Wait(1.0);
			System.out.println("There is another turn, will you take a left (L) or a right (R)?");
			userChoice = sc.nextLine();

			if (userChoice.equals("L")) {
			
				Wait(1.0);
				System.out.println("There is another turn, will you take a left (L) or a right (R)?");
				userChoice = sc.nextLine();

				if (userChoice.equals("L")) {

					// output
					Wait(1.0);
					System.out.println("You are at a dead end.");
					Wait(1.5);
					System.out.println("Click 'Run Main' to replay game.");

				} else {

					// output
					Wait(1.0);
					System.out.println("You are at a dead end.");
					Wait(1.5);
					System.out.println("Click 'Run Main' to replay game.");

				}

			} else {

				if (userChoice.equals("L")) {

					// output
					Wait(1.0);
					System.out.println("You are at a dead end.");
					Wait(1.5);
					System.out.println("Click 'Run Main' to replay game.");

				} else {

					Wait(1.0);
					System.out.println("There is another turn, will you take a left (L) or a right (R)?");
					userChoice = sc.nextLine();

					if (userChoice.equals("L")) {

						// output
						Wait(1.0);
						System.out.println("You have arrived at the exit. Congrats!"); // EXITTTTT!!!

					} else {

						// output
						Wait(1.0);
						System.out.println("You are at a dead end.");
						Wait(1.5);
						System.out.println("Click 'Run Main' to replay game.");

					}

				}

			}

		} else {

			Wait(1.0);
			System.out.println("There is another turn, will you take a left (L) or a right (R)?");
			userChoice = sc.nextLine();

			if (userChoice.equals("L")) {

				Wait(1.0);
				System.out.println("There is another turn, will you take a left (L) or a right (R)?");
				userChoice = sc.nextLine();

				if (userChoice.equals("L")) {

					// output
					Wait(1.0);
					System.out.println("You are at a dead end.");
					Wait(1.5);
					System.out.println("Click 'Run Main' to replay game.");

				} else {

					// output
					Wait(1.0);
					System.out.println("You are at a dead end.");
					Wait(1.5);
					System.out.println("Click 'Run Main' to replay game.");

				}

			} else {

				// output
				Wait(1.0);
				System.out.println("You are at a dead end.");
				Wait(1.5);
				System.out.println("Click 'Run Main' to replay game.");

			}

		}

	}

}
