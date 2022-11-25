import java.util.Scanner;

public class Main3 {

	public static void main(String[] args) {
		// Variable declaration
		Scanner keyedInput = new Scanner(System.in);
		double[] marks = { 34.7, 54.1, 34.8, 99.6, 43.6, 43.2, 65.8, 44.8, 88.6 }; // added new marks
		double total = 0;
		double average;

		System.out.println("These are the marks:"); // output
		for (int i = 0; i <= 8; i = i + 1) { // made for loop repeat 3 more times to compensate for extra marks
			System.out.println(marks[i]);
		}

		for (int i = 0; i <= 8; i = i + 1) { // compensated again
			total = total + marks[i];
		}

		average = total / 8; // processing, compensated again
		average = average * 10; 
		average = Math.round(average);
		average = average / 10;

		System.out.println("The average mark is:"); // outputting average given marks
		System.out.println(average);
	}

}
