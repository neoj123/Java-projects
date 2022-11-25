import java.util.Scanner;

public class Main2 {

	public static void main(String[] args) {
		// Variable declaration
		Scanner keyedInput = new Scanner(System.in);
		String[] friends = new String[5]; // changed so that it could only fit 5 names

		System.out.println("Enter the names of five friends:"); // input
		for (int i = 0; i <= 4; i = i + 1) { // processing, for loop to play 5 times, and to not have to repeat it so many times
			friends[i] = keyedInput.nextLine(); // takes in names 
		}
		
		// outputs second third and fourth name
		System.out.println("The second, third and fourth names listed were:");
		System.out.println("Second: " + friends[1]); 
		System.out.println("Third: " + friends[2]);
		System.out.println("Fourth: " + friends[3]);
	}

}
