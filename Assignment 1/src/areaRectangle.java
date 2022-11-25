import java.util.Scanner; // to get user import

public class areaRectangle {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);		
		
		// Variable declaration
		double length = 0; double width = 0; double area = 0;
		
		// Grabbing information for integers
		System.out.println("What is the length of the rectangle? ");
		length = sc.nextDouble();
		
		System.out.println("What is the width of the rectangle? ");
		width = sc.nextDouble();
		
		// length*width to find the area, this is done after gathering information 
		area = length * width;

		System.out.println("The area of the rectangle is " + area + " unit(s) squared.");

	}

}
