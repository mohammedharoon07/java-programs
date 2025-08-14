import java.util.Scanner;
public class Five {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        String[] belts = new String[3];
        for (int i = 0; i < 3; i++) {
            if (scanner.hasNextLine()) {
                belts[i] = scanner.nextLine().trim().toLowerCase();
            } else {
                System.out.println("Invalid Input");
                return;
            }
        }

        
        for (String status : belts) {
            if (!status.equals("engaged") && !status.equals("disengaged")) {
                System.out.println("Invalid Input");
                return;
            }
        }

        
        boolean allEngaged = true;
        for (String status : belts) {
            if (!status.equals("engaged")) {
                allEngaged = false;
                break;
            }
        }

        
        if (allEngaged) {
            System.out.println("Initiating Warp Drive!");
        } else {
            System.out.println("Hold On! Some Belts are Adrift.");
        }

        scanner.close();
    }
}