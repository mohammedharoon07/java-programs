package day3;
import java.util.Scanner;
public class assignment1 {


	    public static void main(String[] args) {

	        Scanner scanner = new Scanner(System.in);

	        

	        int x = scanner.nextInt();       

	        int y = scanner.nextInt();       

	        double s = scanner.nextDouble();

	        double r = scanner.nextDouble();

	        double l = scanner.nextDouble(); 

	      

	        if (s > r && 2 * s < r) {

	            System.out.println("Invalid Input");

	        } else {

	            double total = (x * s) + (y * r);

	            if (l < total) {

	                System.out.println("Monthly Pass");

	            } else {

	                System.out.println("Solo Trail + Roundabout Ride");

	            }

	        

	        scanner.close();
	    }
}
}
	    
	        


	




