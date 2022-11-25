import java.util.Scanner; // to get user import
import java.lang.Math; // to be able to square the diameter


public class Main {

	public static void main(String[] args) {
		
	// variable declarations
	String name = "";
	String age = "";
	double money = 0;
	Scanner sc = new Scanner(System.in);
	
	
	// get user name
	System.out.println("Hi, my name is Catfish. What's your name? ");
	name = sc.nextLine();

	// Outpout
	System.out.println("Hello " + name);	
	
	// get user age
	System.out.println("How old are you? ");
	age = sc.nextLine();
	System.out.println("Wow! I'm " + age + " years old too!");
	
	// money
	System.out.println("How many dollars do you have in your bank account?");
	money = sc.nextDouble();
	System.out.println("YOU HAVE " + money + "! You're so POOR!");
	
	}

}