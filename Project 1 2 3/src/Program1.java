import java.util.Scanner; // to get user import

public class Program1 {

	public static void main(String[] args) {

		// variable declarations
		final double WATERUSE = 1.5;
		int compMonCombo;
		double totalWaterUse;
		Scanner sc = new Scanner(System.in);

		// get amount of computer/monitor combos
		System.out.println("How many computer/monitor combos do you own? ");
		compMonCombo = sc.nextInt();

		// arithmetic operation to find total water usage
		totalWaterUse = compMonCombo * WATERUSE;

		// Output
		System.out.println("If you have " + compMonCombo + " computer/monitor combos, it took " + totalWaterUse + " tons of water to manufacture.");

	}

}