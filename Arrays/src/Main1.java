import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		// variable declaration
		Scanner keyedInput = new Scanner(System.in);
		int[] numbers = new int[20]; // changed so that it can fit 20 variables
		int total = 0; // total is there so that it can used to display the sum by adding number[i] to it

		System.out.println("Enter twenty integers and they will be added together:"); // input
		for (int i = 0; i <= 19; i = i + 1) { // processing, uses for loop so that it doesn't have to repeat 20 times
			numbers[i] = keyedInput.nextInt(); // takes in name
		}

		for (int i = 0; i <= 19; i = i + 1) {
			total = total + numbers[i]; // adds everything together, processing 
		}

		System.out.println("The sum of those numbers is:"); // the sum
		System.out.println(total); // total
	}

}
