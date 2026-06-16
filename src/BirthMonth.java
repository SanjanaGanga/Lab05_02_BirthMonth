import java.util.Scanner;

public class BirthMonth {
    public static void main(String[] args) {
        //Scanner to read from the console
        Scanner in = new Scanner(System.in);

        // Declare variables
        int birthMonth = 0;
        String trash = ""; // To display invalid input

        // Prompt the user to enter their birth month
        System.out.print("Enter your birth month (1 - 12): ");

        // Verify if the input is an integer
        if (in.hasNextInt()) {
            birthMonth = in.nextInt();
            in.nextLine();

            //Check is user entered a valid birth month
            if (birthMonth >= 1 && birthMonth <= 12) {
                System.out.println("Your birth month is: " + birthMonth);
            } else {
                System.out.println("You entered an incorrect month value: " + birthMonth);
            }
        } else {
            // Not an integer
            trash = in.nextLine();
            System.out.println("Error: '" + trash + "' is not a valid integer.");
            System.out.println("Run the program again and enter a valid number");
        }
    }
}