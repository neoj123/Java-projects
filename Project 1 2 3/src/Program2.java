import java.util.Scanner; // to get user import

public class Program2 {

	public static void main(String[] args) {

		// variable declarations
		final double TAXRATE = 0.13;
		final double COSTUSB = 19.99;
		final double COSTKEYBOARD = 49.99;
		final double COSTCOMPUTERMOUSE = 25.99;
		int numUSB;
		int numKeyboard;
		int numCompMouse;
		double subtotal;
		double taxAmount;
		double grandTotal;
		Scanner sc = new Scanner(System.in);

		// get amount of USB storage devices bought
		System.out.println("How many USB storage devices would you like to purchase? ");
		numUSB = sc.nextInt();

		// get amount of keyboards bought
		System.out.println("How many keyboards would you like to purchase? ");
		numKeyboard = sc.nextInt();

		// get amount of computer mice bought
		System.out.println("How many computer mice would you like to purchase? ");
		numCompMouse = sc.nextInt();

		// arithmetic operation to find subtotal
		subtotal = numUSB * COSTUSB + numKeyboard * COSTKEYBOARD + numCompMouse * COSTCOMPUTERMOUSE;

		// arithmetic operation to find amount of tax
		taxAmount = subtotal * TAXRATE;

		// arithmetic operation to find grand total
		grandTotal = subtotal + taxAmount;

		// Output
		System.out.print("Your subtotal is $" + subtotal + "\n");
		System.out.print("Your taxes are $" + taxAmount + "\n");
		System.out.println("Your grand total is $" + grandTotal);

	}

}