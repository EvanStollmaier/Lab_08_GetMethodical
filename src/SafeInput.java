import java.util.Scanner;

public class SafeInput
{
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
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
            if(retString.isEmpty())
            {
                System.out.println("You must enter at least one character. Please try again");
            }
        }while(retString.isEmpty());

        return retString;
    }

    /**
     *
     * @param pipe - the Scanner to use for input
     * @param prompt - the prompt to display to the user
     * @return - an integer
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        boolean done = false;
        String trash = "";

        do {
            System.out.print(prompt + ": ");
            if(pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the buffer
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer. You entered: " + trash);
            }
        }while(!done);

        return retInt;
    }

    /**
     * get any double from user
     * @param pipe - the Scanner to use for input
     * @param prompt - the prompt to display to the user
     * @return - any double
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        boolean done = false;
        String trash = "";

        do {
            System.out.print(prompt + ": ");
            if(pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the buffer
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer. You entered: " + trash);
            }
        }while(!done);

        return retVal;
    }

    /**
     * get an int within a range
     * @param pipe - the Scanner to use for input
     * @param prompt - the prompt to display to the user
     * @param low - the lowest acceptable int
     * @param high - the highest acceptable int
     * @return - an int within the range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean done = false;
        String trash = "";

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the buffer
                if(retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter an integer between " + low + " and " + high + ". You entered: " + retVal);
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer. You entered: " + trash);
            }
        }while(!done);

        return retVal;
    }
    /**
     * get an int within a range
     * @param pipe - the Scanner to use for input
     * @param prompt - the prompt to display to the user
     * @param low - the lowest acceptable int
     * @param high - the highest acceptable int
     * @return - an int within the range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        boolean done = false;
        String trash = "";

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the buffer
                if(retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a double between " + low + " and " + high + ". You entered: " + retVal);
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a double. You entered: " + trash);
            }
        }while(!done);

        return retVal;
    }

    /**
     * get a yes/no confirmation from the user
     * @param pipe - the Scanner to use for input
     * @param prompt - the prompt to display to the user
     * @return - true for Y, false for N
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean retVal = false;
        String response = "";
        boolean done = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().toUpperCase();
            if(response.equals("Y"))
            {
                retVal = true;
                done = true;
            }
            else if(response.equals("N"))
            {
                retVal = false;
                done = true;
            }
            else
            {
                System.out.println("You must enter Y or N. You entered: " + response);
            }
        }while(!done);

        return retVal;
    }

    /**
     * get a string that matches a regular expression
     * @param pipe - the Scanner to use for input
     * @param prompt - the prompt to display to the user
     * @param regEx - the regular expression the input must match
     * @return - a string that matches the regular expression
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retString = "";
        boolean done = false;

        do {
            System.out.print(prompt + "[" + regEx +": ");
            retString = pipe.nextLine();
            if(retString.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("You must enter a string that matches the pattern: " + regEx + ". You entered: " + retString);
            }
        }while(!done);

        return retString;
    }
}
