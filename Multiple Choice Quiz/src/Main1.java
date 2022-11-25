import java.util.Scanner;

public class Main1 {

	// the wait command to make everything feel nicer
	static void Wait(double seconds) throws InterruptedException {
		seconds = seconds * 1000; // uses sleep command whilst using a double variable.
		Thread.sleep((long) seconds); // uses thread.sleep to wait seconds before continuing
	}

	public static void main(String[] args) throws InterruptedException {

		// variable declaration
		Scanner sc = new Scanner(System.in);
		int correctGuesses = 0;
		int incorrectGuesses = 0;
		double percentCorrect = 0;
		final double NUMBER_OF_QUESTIONS = 6; // number of questions
		String userAns;

		// input
		System.out.println("Is an elephant a Fruit (F) or an Animal (A)?");
		userAns = sc.nextLine(); // input

		// if answer is correct, then add 1 to correct guesses, else add one to incorrect guesses
		// two different answers to account for case sensitivity
		if (userAns.equals("A") || userAns.equals("a")) {
			Wait(0.5);
			System.out.println("Correct");
			correctGuesses = correctGuesses + 1; // processing, counter for correct guesses

		} else {
			Wait(0.5);
			System.out.println("Incorrect");
			incorrectGuesses = incorrectGuesses + 1; // processing, counter for in correct guesses

		}

		Wait(1.3);
		System.out.println("Is a watermelon a Fruit (F) or a Colour (C)?");
		userAns = sc.nextLine();

		if (userAns.equals("F") || userAns.equals("f")) {
			Wait(0.5);
			System.out.println("Correct");
			correctGuesses = correctGuesses + 1;

		} else {
			Wait(0.5);
			System.out.println("Incorrect");
			incorrectGuesses = incorrectGuesses + 1;

		}

		Wait(1.3);
		System.out.println("Is a dog a Colour (C) or an Animal (A)?");
		userAns = sc.nextLine();

		if (userAns.equals("A") || userAns.equals("a")) {
			Wait(0.5);
			System.out.println("Correct");
			correctGuesses = correctGuesses + 1;

		} else {
			Wait(0.5);
			System.out.println("Incorrect");
			incorrectGuesses = incorrectGuesses + 1;

		}

		Wait(1.3);
		System.out.println("Is blue a Colour (C) or a Fruit (F)?");
		userAns = sc.nextLine();

		if (userAns.equals("C") || userAns.equals("c")) {
			Wait(0.5);
			System.out.println("Correct");
			correctGuesses = correctGuesses + 1;

		} else {
			Wait(0.5);
			System.out.println("Incorrect");
			incorrectGuesses = incorrectGuesses + 1;

		}

		Wait(1.3);
		System.out.println("Is a banana a Colour (C) or a Fruit (F)");
		userAns = sc.nextLine();

		if (userAns.equals("F") || userAns.equals("f")) {
			Wait(0.5);
			System.out.println("Correct");
			correctGuesses = correctGuesses + 1;

		} else {
			Wait(0.5);
			System.out.println("Incorrect");
			incorrectGuesses = incorrectGuesses + 1;

		}

		Wait(1.3);
		System.out.println("Is orange a Colour (C) or a Fruit (F)");
		userAns = sc.nextLine();

		// if the user answers colour or fruit, they will be correct
		if (userAns.equals("F") || userAns.equals("f") || userAns.equals("C") || userAns.equals("c")) {
			Wait(0.5);
			System.out.println("Both answers are correct!");
			correctGuesses = correctGuesses + 1;

		} else {
			Wait(0.5);
			System.out.println("C'mon, how do you mess that up");
			incorrectGuesses = incorrectGuesses + 1;

		}

		percentCorrect = correctGuesses / NUMBER_OF_QUESTIONS * 100; // processing to find percentage of correct guesses

		// final output for results
		Wait(1.3);
		System.out.println("Your results: ");
		Wait(0.5);
		System.out.println(correctGuesses + " guesses correct.");
		Wait(0.3);
		System.out.println(incorrectGuesses + " guesses incorrect.");
		Wait(0.3);
		System.out.printf("%.1f", percentCorrect); // round to 1 decimal
		System.out.print("%");

	}

}
