import java.util.Scanner;

public class Main2 {

	public static void main(String[] args) {
		// Variable declaration
		Scanner sc = new Scanner(System.in);

		System.out.println("Please enter a string and the program will output the number of characters in the string"); // input
		String word = sc.nextLine();
		System.out.println(word.length()); // processing and output

		System.out.println("Enter a string using lowercase letters and the program will output it in uppercase"); // input
		String lowercase = sc.nextLine();
		System.out.println(lowercase.toUpperCase()); // processing and output

		System.out.println("Enter a string and the program will output the letter at the fourth spot"); // input
		String fourthSpot = sc.nextLine();
		System.out.println(fourthSpot.charAt(3)); // processing and output

		System.out.println("Enter two strings and the program will tell you if they are identical"); // input
		String word1 = sc.nextLine();
		String word2 = sc.nextLine();
		if (word1.equals(word2)) {
			System.out.println("They are indentical"); // processing and output
		} else {
			System.out.println("They are not indentical"); // processing and output
		}
		
		System.out.println("Enter a string and then a letter and the program will tell you if the letter is found in the string"); // input
		String word_1 = sc.nextLine();
		String letter = sc.nextLine();
		if (word_1.contains(letter)) {
			System.out.println("This letter is found in the word");
		} else {
			System.out.println("This letter is not found in the word");
		}
			
		System.out.println("Enter a string that is at least 8 characters long and the program will output characters 4 to 6"); // input
		String word_4_5_6 = sc.nextLine();
		System.out.println(word_4_5_6.charAt(3)); // processing and output
		System.out.println(word_4_5_6.charAt(4)); // processing and output
		System.out.println(word_4_5_6.charAt(5)); // processing and output

		System.out.println("Enter a string that contains at least one 'a' and the program will then replace all occurences of the letter 'a' with 'x'"); // input
		String wordReplace = sc.nextLine();
		System.out.println(wordReplace.replace("a", "x")); // processing and output

	}
}
