import java.util.Scanner;
/**
 * Falling Distance gets user import to see how many seconds you want to calculate distance for
 * 1) Create Method
 * 2) Calculate Distance
 * 3) Output
 *
 * @author Lorence Sacco Salerno
 * @version v5.1.2026
 * @since March 13, 2026
 */

public class FallingDistance_Starter{
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;
    public static void main (String[] args) {
        double distance;
        int numOfSecs;
        Scanner keyboard = new Scanner(System.in);
        //Display Please enter how many seconds to compute:
        System.out.print("Please enter how many seconds to compute: ");
        numOfSecs = keyboard.nextInt();
        System.out.println("\nTime(secs)\tDistance(m)");
        System.out.println("==========\t===========");
        for(int i=1;i<=numOfSecs;i++){
            distance = getDistance(i);
            System.out.printf("%d\t\t%.2f\n",i, distance);
        }//loop that runs for each second
    } //end main()

    /**
     * Method to compute distance based on number of seconds object travels in gravity
     * @param secs Seconds passed in from main()
     * @return distance based on number of seconds
     */
    public static double getDistance(int secs){
        return 0.5*ACCELERATION*Math.pow(secs,2);
    }//end getDistance()
}//end class