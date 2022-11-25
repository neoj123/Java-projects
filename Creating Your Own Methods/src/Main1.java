import java.util.Scanner;

public class Main1 {

	// DESCRIPTION: takes two integers and multiplies them together, then prints it
	// PARAMETERS: int, int
	// RETURN TYPE: none
	public static void area(int n1, int n2) {

		int area = n1 * n2;
		System.out.println("The area is " + area + " m^2 (only takes integer)");

	}

	// DESCRIPTION: takes the square root of area divided by pi which gives you the
	// radius and outputs it
	// PARAMETERS: double
	// RETURN TYPE: none
	public static void radius(double areaOfCirc) {

		double radius = Math.sqrt(areaOfCirc / Math.PI);
		System.out.println("The radius is " + radius + " m");
	}

	// DESCRIPTION: divides constant velocity by time to find out acceleration
	// PARAMETERS: double, double
	// RETURN TYPE: none
	public static void acceleration(double v, double t) {

		double acceleration = v / t;
		System.out.println("The acceleration is " + acceleration + " m/s^2");

	}

	// DESCRIPTION: uses slope formula of y2 - y1 over x2 - x1
	// PARAMETERS: double, double, double, double
	// RETURN TYPE: none
	public static void slope(double a, double b, double c, double d) {

		double slope = (b - d) / (a - c);
		System.out.println("The slope is " + slope);

	}

	// DESCRIPTION: takes a number and puts it into a for loop and makes it so that
	// as long as i is less than the inputed number, it will multiply it by i, which
	// continues to go up until the inputed number is reached. total has to equal 1,
	// because 0 times anything is always 0. i starts at 1 because if it was 0, then
	// the end number would be 0.
	// PARAMETERS: int
	// RETURN TYPE: int
	static int factorial(int numFactorial) {

		int total = 1;

		for (int i = 1; i <= numFactorial; i++) {

			total = total * i;

		}

		return total;

	}

	public static void main(String[] args) {

		// Variable declaration
		Scanner sc = new Scanner(System.in);

		// output options
		System.out.println("Welcome to the Mathematical Calculator.");
		System.out.println("Please enter your choice:");
		System.out.println("1. Calculate area of a rectangle given length and width");
		System.out.println("2. Calculate radius of a circle given area");
		System.out.println("3. Calculate acceleration given constant velocity and time");
		System.out.println("4. Calculate the slope of a line given two points");
		System.out.println("5. Calculate the factorial of a number");

		int userChoice = sc.nextInt();

		// Uses switch method for choices
		switch (userChoice) {

		case 1:

			// input
			System.out.println("Please enter the length in meters.");
			int n1 = sc.nextInt();
			System.out.println("Please enter the width in meters.");
			int n2 = sc.nextInt();

			// output, takes the area method and uses variables n1 and n2.
			area(n1, n2);

			break;

		case 2:

			// input
			System.out.println("Please enter the area in meters^2.");
			double areaOfCirc = sc.nextDouble();

			// output
			radius(areaOfCirc);
			break;

		case 3:

			// input
			System.out.println("Please enter the velocity in meters per second");
			double v = sc.nextDouble();
			System.out.println("Please enter the time in seconds");
			double t = sc.nextDouble();

			// output
			acceleration(v, t);

			break;

		case 4:

			// input
			System.out.println("Please enter the x-value of the first point");
			double a = sc.nextDouble();
			System.out.println("Please enter the y-value of the first point");
			double b = sc.nextDouble();
			System.out.println("Please enter the x-value of the second point");
			double c = sc.nextDouble();
			System.out.println("Please enter the y-value of the second point");
			double d = sc.nextDouble();

			// output
			slope(a, b, c, d);
			break;

		default:
			// input
			System.out.println("Please enter the number of the factorial you want");
			int n = sc.nextInt();

			// output
			System.out.println("The factorial of " + n + " is " + factorial(n));

			break;

		}

	}

}
