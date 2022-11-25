import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// variable declarations
		try {
		double x; 
		double y;
		double ans;
		
		Scanner sc = new Scanner(System.in);
		
		// getting input for variables
		System.out.println("Enter variable x");
		x = sc.nextDouble();
		
		
		System.out.println("Enter variable y");
		y = sc.nextDouble();	
		
		ans = x + y;
		System.out.println("The answer is " + ans);
		
		} catch (Exception e){
		      System.out.println("Something went wrong.");
			}
		}
	}
		
