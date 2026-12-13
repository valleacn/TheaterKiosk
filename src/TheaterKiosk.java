
import java.util.Scanner;

public class TheaterKiosk
{
    public static void main(String[] args)
    {
        // Create a Scanner to read from the console
        // Declare age
        // Prompt the user to enter their age
        // If the input is a valid int
        //     Read age
        //     If age is 21 or over
        //         Output that they get a wrist band
        //     End if (do nothing if under 21)
        // Else
        //     Read the bad input as a String and tell the user to run again
        // End if

        Scanner in = new Scanner(System.in);
        int age = 0;
        String trash = "";

        System.out.print("Enter your age: ");

        if (in.hasNextInt())
        {
            age = in.nextInt();
            in.nextLine(); // clear the buffer

            if (age >= 21)
            {
                System.out.println("You are " + age + ". You get a paper wrist band!");
            }
        }
        else
        {
            trash = in.nextLine();
            System.out.println("You said your age was: " + trash);
            System.out.println("Run the program again and enter a valid age!");
        }
    }
}
 