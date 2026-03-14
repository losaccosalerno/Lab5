import java.util.Scanner;
/**
 * Prime Starter will get a number from user, test to see if it is a prime, run in a do while loop to so you can play again
 * 1) Input numbers to be tested
 * 2) Output prime or not prime
 * 3) Test or no test again
 *
 * @authore Lorence Sacco Salerno
 * @version v5.2.0.26
 * @since March 13, 2026
 */

public class Prime_Starter{ //Remove _Starter.
    public static void main (String[] args) {
        ////vars
        boolean isPrime;
        int number; //original number to test
        String playAgain; //string to test to calc another number
        do{ //get program working first and then incorporate do while to play again
        ////Input
        System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
        Scanner keyboard = new Scanner (System.in);
        number = keyboard.nextInt();
        ////Operations
        isPrime = testForPrime(number);
        if(isPrime)
            System.out.println(number + " is a prime number");
        else
            System.out.println(number + " is not a prime number");

        System.out.print("Enter yes to test another number, no to quit: ");
        playAgain = keyboard.next();
        }while (playAgain.equalsIgnoreCase("yes"));
    }//end main

    /**
     * Insert javadocs here - description, @param, @return
     */
    public static boolean testForPrime(int inNumber){
        int inNumberSqRt;
        inNumberSqRt = (int)Math.sqrt(inNumber);
        boolean isPrimeMeth = true; 
        for (int i=2;isPrimeMeth&&i<=inNumberSqRt; i++){
            if(inNumber%i==0)
                isPrimeMeth = false;
        }
        return isPrimeMeth;
    }//end testForPrime
}//end Prime
