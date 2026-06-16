import java.util.Scanner;

public class Input {
    private static Scanner scn = new Scanner(System.in);

    public static void waitForUserToPressEnter(String prompt) {

        System.out.print(prompt);
        scn.nextLine();
    }


    public static void checkRestrictions(int minInclusive, int maxExclusive, int userInt){
        if (userInt < minInclusive || userInt >= maxExclusive) {
            String prompt = ("The number " + userInt + " isn't an option. Try again.");
            userInt = getUserInt(minInclusive, maxExclusive, prompt);
        }
    }
    public static String getUserString(String prompt){
        System.out.print(prompt);// prompt == int
        String userInput = scn.next();
        return userInput;
    }

    public static int getUserInt(int minInclusive, int maxExclusive, String prompt) {
        int userInt = 0; //Initialization
        String userInput;
        System.out.print(prompt);// prompt == int
        userInput = scn.next();
        boolean validInt = false;

        while (!validInt)
        {
            try
            {
                userInt = Integer.parseInt(userInput);
                validInt = true; // we only set 'validInt = true' if userStr was successfully parsed as an int
                checkRestrictions( minInclusive,maxExclusive, userInt);
            }

            catch (NumberFormatException e) {
                prompt = ("'" + userInput + "' is not a valid integer. Try again.");
                userInt = getUserInt(minInclusive, maxExclusive, prompt);
                checkRestrictions( minInclusive,maxExclusive, userInt);
                validInt = true;

            }
        }

        return userInt;
    }
}