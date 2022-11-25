import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {

		ask_question(); // Function
	}

	static void ask_question() { // Function being performed

		// Variable declaration
		Scanner sc = new Scanner(System.in);

		// Discount bracket
		final double BRACKET1 = 40.00;
		final double BRACKET2 = 80.00;
		final double BRACKET3 = 120.00;

		// Discounts
		final double DISCOUNT1 = 0.10;
		final double DISCOUNT2 = 0.20;
		final double DISCOUNT3 = 0.30;
		final double DISCOUNT4 = 0.40;
		try {
			double price;

			// get price from user
			System.out.println("Enter the price ($): ");
			price = sc.nextDouble();

			// processing and output
			// $0.01-$40.00
			if (price <= BRACKET1 && price >= 0.01) {
				System.out.print("You spent: $");
				System.out.printf("%.2f", price); // "%.2f" rounds and displays the number/variable to 2 decimal places;
													// can be changed
				System.out.println("\nYou are saving: " + DISCOUNT1 * 100 + "%"); // \n is used to properly space out
																					// lines
				System.out.print("You are saving: $");
				System.out.printf("%.2f", price * DISCOUNT1);
				System.out.print("\nYour total is: $");
				System.out.printf("%.2f", price - price * DISCOUNT1);

			}

			// $40.01 - $80.00
			else if (price <= BRACKET2 && price > BRACKET1) {
				System.out.print("You spent: $");
				System.out.printf("%.2f", price);
				System.out.println("\nYou are saving: " + DISCOUNT2 * 100 + "%");
				System.out.print("You are saving: $");
				System.out.printf("%.2f", price * DISCOUNT2);
				System.out.print("\nYour total is: $");
				System.out.printf("%.2f", price - price * DISCOUNT2);

			}

			// $80.01 - $120.00
			else if (price <= BRACKET3 && price > BRACKET2) {
				System.out.print("You spent: $");
				System.out.printf("%.2f", price);
				System.out.println("\nYou are saving: " + DISCOUNT3 * 100 + "%");
				System.out.print("You are saving: $");
				System.out.printf("%.2f", price * DISCOUNT3);
				System.out.print("\nYour total is: $");
				System.out.printf("%.2f", price - price * DISCOUNT3);

			}

			// over $120
			else if (price > BRACKET3) {
				System.out.print("You spent: $");
				System.out.printf("%.2f", price);
				System.out.println("\nYou are saving: " + DISCOUNT4 * 100 + "%");
				System.out.print("You are saving: $");
				System.out.printf("%.2f", price * DISCOUNT4);
				System.out.print("\nYour total is: $");
				System.out.printf("%.2f", price - price * DISCOUNT4);
			}
		} catch (Exception e) { // If an appropriate number isn't entered, it will catch the exception and redo the function
			ask_question();
		}

	}

}