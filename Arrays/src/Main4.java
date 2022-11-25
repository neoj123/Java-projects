import java.util.Scanner;

public class Main4 {

	public static void main(String[] args) {
		// Variable declaration
		Scanner sc = new Scanner(System.in);
		double[] marks = new double[5]; // array holds 5 numbers
		final int TOTAL_MARKS = 5;
		double total = 0;
		double average;

		System.out.println("Hello, welcome to average mark calculator.");
		System.out.println("Please enter your 5 marks:"); // input
		for (int i = 0; i <= 4; i = i + 1) { // processing, uses for loop so that it doesn't have to repeat 20 times
			marks[i] = sc.nextInt(); // takes in name
		}

		for (int i = 0; i <= 4; i = i + 1) {
			total = total + marks[i]; // adds everything together, processing 
		}

		average = total / TOTAL_MARKS; // processing, compensated again

		System.out.println("Your average is:"); // outputting average
		System.out.println(average + "%");
	}

}