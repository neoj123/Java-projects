import java.util.Scanner; // to get user import

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		// Constant Variable (does not change)
		
		
		// Variable declaration
		int length = 0; int width = 0; int area = 0;
		
		
		// Grabbing information for integers
		System.out.println("What is the length of the rectangle? ");
		length = sc.nextInt();
		System.out.println("The length is " + length);
		
		System.out.println("What is the width of the rectangle? ");
		width = sc.nextInt();
		
		// length*width to find the area, this is done after gathering information 
		area = length * width;

		
		System.out.println("The area of the rectangle is " + area);

		

	}

}
