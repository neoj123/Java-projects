import java.util.Scanner; // to get user import

public class Program3 {

	public static void main(String[] args) {

		// variable declarations
		double yearlyWage;
		double incomeTax1;
		double incomeTax2;
		double incomeTax3;
		double incomeTax4;
		double incomeTax5;
		double taxBracket1;
		double taxBracket2;
		double taxBracket3;
		double taxBracket4;
		double taxBracket5;
		double totalIncomeTax;

		Scanner sc = new Scanner(System.in);
		
		// get yearly wage
		System.out.println("What is your yearly wage ($)? ");
		yearlyWage = sc.nextInt();		
		
		// arithmetic operation to find total water usage
		
		incomeTax1 = 50197 % yearlyWage;
		incomeTax2 = 100392 % yearlyWage;
		incomeTax3 = 155625 % yearlyWage;
		incomeTax4 = 221708 % yearlyWage;
		incomeTax5 = 343026 % yearlyWage;
		
		taxBracket1 = incomeTax1 * 0.15;
		taxBracket2 = incomeTax2 * 0.205;
		taxBracket3 = incomeTax3 * 0.26;
		taxBracket4 = incomeTax4 * 0.29;
		taxBracket5 = incomeTax5 * 0.33;

		totalIncomeTax = yearlyWage - taxBracket1 - taxBracket2 - taxBracket3 - taxBracket4 - taxBracket5;

		// Output
		System.out.println("Your income tax for this year is " + totalIncomeTax);

	}

}