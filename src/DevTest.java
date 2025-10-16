import java.sql.SQLOutput;
import java.util.Scanner;

public class DevTest
{
    static void main(String[] args)
    {
Scanner in = new Scanner(System.in);

// Test getNonZeroLenString
        String name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name + "!");

        // 2nd test for library

        name = SafeInput.getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name + "!");
    }
    // Method defs go here

    /**
     * Get a non-zero length string from the user
     * @param pipe
     * @param prompt
     * @return
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do {
            System.out.print(prompt);
            retString = pipe.nextLine();
            if(retString.isEmpty())
            {
                System.out.println("You must enter at least one character. Please try again");
            }
        }while(retString.isEmpty());

        return retString;
    }
}
