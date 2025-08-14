package day3;
import java.util.Scanner;

public class Six{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float[] pressures = new float[4];
        String[] positions = {"Front-left", "Rear-left", "Rear-right", "Front-right"};

    
        for (int i = 0; i < 4; i++) {
            pressures[i] = sc.nextFloat();
        }

        
        for (int i = 0; i < 4; i++) {
            System.out.print(positions[i] + " : ");
            if (pressures[i] < 33.0) {
                System.out.println("Inflate");
            } else if (pressures[i] > 33.0) {
                System.out.println("Deflate");
            } else {
                System.out.println("Untouched");
            }
        }

        sc.close();
    }
}

