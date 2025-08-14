package day3;
import java.util.Scanner;

public class Four {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        int x = sc.nextInt();     

        int y = sc.nextInt();      

        double ti = sc.nextDouble(); 

        double tj = sc.nextDouble(); 


        if (x <= 0 || x >= 32767 || y <= 0 || y >= 32767) {
            System.out.println("Invalid Input");

            return;

        }



        int tiMinutes = convertToMinutes(ti);

        int tjMinutes = convertToMinutes(tj);


        
        if (tjMinutes >= tiMinutes) {
            System.out.println("Invalid Input");
            return;
        }

        
        double availableTime = (tiMinutes - tjMinutes) / 60.0;

        
        double requiredTime = (double) x / y;

        if (requiredTime <= availableTime) {
            System.out.println("Yes");

        } else {
            System.out.println("No");

        }

        sc.close();
    }


    
    private static int convertToMinutes(double time) {
        int hours = (int) time;
        int minutes = (int) Math.round((time - hours) * 100); 

        
        if (minutes < 0 || minutes >= 60) {
            return -1;  
        }
        return hours * 60 + minutes;

    }
}
