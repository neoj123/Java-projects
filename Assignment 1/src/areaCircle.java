import java.util.Scanner; // get user input
import java.lang.Math; // used to square the diameter

public class areaCircle {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		// variable declaration
		double diameter = 0; double pi = 3.14; double area = 0; 
		
		// introduction of what to do, and to get the diameter of the circle
		System.out.println("Please enter diameter of the circle to find the area.");
		diameter = sc.nextDouble();
	
		// creating a new variable to demonstrate the proper formula
		double dSquared = Math.pow(diameter, 2);
		
		// pi*diameter^2/4 is the formula to find area of a circle
		area = pi * dSquared / 4;
		
		// output to tell user the area of the circle
		System.out.println("The area of the circle is " + area + " unit(s) squared.");

	}
}