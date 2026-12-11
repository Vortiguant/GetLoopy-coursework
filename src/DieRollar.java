import java.util.Random;
import java.util.Scanner;

public class DieRollar {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner input = new Scanner(System.in);
        String again;
        do {
            int roll = 0;
            int die1;
            int die2;
            int die3;
            System.out.printf("%6s %6s %6s %6s %6s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("----------------------------------");
            do {
                die1 = random.nextInt(6) + 1;
                die2 = random.nextInt(6) + 1;
                die3 = random.nextInt(6) + 1;
                roll++;
                System.out.printf("%6d %6d %6d %6d %6d%n", roll, die1, die2, die3, die1 + die2 + die3);
            } while (die1 != die2 || die2 != die3);
            do {
                System.out.print("Roll again? [Y/N]: ");
                again = input.hasNextLine() ? input.nextLine().trim() : "N";
                if (!again.equalsIgnoreCase("Y") && !again.equalsIgnoreCase("N")) {
                    System.out.println("Please enter Y or N.");
                }
            } while (!again.equalsIgnoreCase("Y") && !again.equalsIgnoreCase("N"));
        } while (again.equalsIgnoreCase("Y"));
    }
}
