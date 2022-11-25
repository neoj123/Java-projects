import java.util.Scanner;

class Main1 {

	public static void main(String[] args) {

		// Variable declaration
		Scanner sc = new Scanner(System.in);
		final int MIN_CHOICE_1 = 0;
		final int MAX_CHOICE_1 = 10;
		final int AMOUNT_1 = 1;
		final int MIN_CHOICE_2 = 100;
		final int MAX_CHOICE_2 = 10;
		final int AMOUNT_2 = 10;
		final int MIN_CHOICE_3 = 50;
		final int MAX_CHOICE_3 = 500;
		final int AMOUNT_3 = 50;
		final int MIN_CHOICE_4 = 6000;
		final int MAX_CHOICE_4 = 1000;
		final int AMOUNT_4 = 1000;

		// output options
		System.out.println("Welcome to For Loop game.");
		System.out.println("Please enter your choice:");
		System.out.println("1. Count from 0 to 10 by 1");
		System.out.println("2. Count from 100 to 0 by 10");
		System.out.println("3. Count from 50 to 500 by 50");
		System.out.println("4. Count from 6000 to 1000 by 1000");

		int userChoice = sc.nextInt();

		// Uses switch method for choices
		switch (userChoice) {

		case 1:
			for (int i = MIN_CHOICE_1; i <= MAX_CHOICE_1; i = i + AMOUNT_1) {
				System.out.println(i);
			}
			break;

		case 2:
			for (int i = MIN_CHOICE_2; i >= MAX_CHOICE_2; i = i - AMOUNT_2) {
				System.out.println(i);
			}
			break;

		case 3:
			for (int i = MIN_CHOICE_3; i <= MAX_CHOICE_3; i = i + AMOUNT_3) {
				System.out.println(i);
			}
			break;

		default:
			for (int i = MIN_CHOICE_4; i >= MAX_CHOICE_4; i = i - AMOUNT_4) {
				System.out.println(i);
			}
			break;
		}
	}
}