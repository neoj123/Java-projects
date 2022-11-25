import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		// Variable Declaration
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter two numbers and the program will display the largest of the two"); // input
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		System.out.println(Math.max(num1, num2)); // processing and output

		System.out.println("Please enter two numbers and the program will display the smallest of the two"); // input
		int num_1 = sc.nextInt();
		int num_2 = sc.nextInt();
		System.out.println(Math.min(num_1, num_2)); // processing and output

		System.out.println("Please enter two numbers and the program will display the first number to the power of the second number"); // input
		int num = sc.nextInt();
		int power = sc.nextInt();
		System.out.println(Math.pow(num, power)); // processing and output

		System.out.println("Please enter side lengths and the program will display the length of the hypotenuse"); // input
		int sideA = sc.nextInt();
		int sideB = sc.nextInt();
		System.out.println(Math.hypot(sideA, sideB)); // processing and output

		System.out.println("Please enter a double and it will be rounded down"); // input
		double roundDown = sc.nextDouble();
		System.out.println(Math.floor(roundDown)); // processing and output

		System.out.println("Please enter a double and it will be rounded up"); // input
		double roundUp = sc.nextDouble();
		System.out.println(Math.ceil(roundUp)); // processing and output
		
		System.out.println("Please enter a number and it will be square rooted"); // input
		int squareRoot = sc.nextInt();
		System.out.println(Math.sqrt(squareRoot)); // processing and output

		System.out.println("Please enter an angle and it will be converted to radians");
		int angle = sc.nextInt();
		System.out.println(Math.toRadians(angle)); // processing and output
		
	}

}
