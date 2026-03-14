import java.util.Scanner;
import java.io.*; //Note - Since we are using multiple classes from java.io, we can use the * wildcard vs listing each individually. Any 2+, it is best to use *
/**
 * Program Description read values from a text input file. For each line of numbers it will determine the number of As, Bs, Cs, Ds, Fs, the lowest score, the highest score, and the average.
 * 1) Input File Name
 * 2) Output File Name
 * 3) Grade Processing
 * 4) Retrieve the Output File
 *
 * @author Lorence Sacco Salerno
 * @version v5.3.0.2026
 * @since March 13, 2026
 */

public class Grades_Starter{ //Remove _Starter.
    public static void main (String[] args) throws IOException{ //look how small main() is when we divide and conquer into (resusable) methods! Only 4 lines!!!
        String inFile, outFile;
        inFile = getInFile();
        outFile = getOutFile();
        processFile(inFile,outFile);
    }//end main

    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner //NOTE - Description only for return
     */
    public static String getInFile(){
        File file;
        String fileName;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (ie input.txt): ");
        fileName = keyboard.nextLine();
        file = new File(fileName);
        while(!file.exists()){
            System.out.print("Enter the name of the input file (ie output.txt): ");
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }
        return fileName;
    }//end getInFile()

    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner //NOTE - Description only for return
     */
    public static String getOutFile(){ 
        Scanner keyboard = new Scanner(System.in);
        String fileName;
        System.out.print("Enter the name of the input file (ie input.txt): ");
        fileName = keyboard.nextLine();
        return fileName;
    }

    /**
     * Process file grades for percentages given
     * @param will be processed filed out
     */
    public static void processFile(String inInFile, String inOutFile) throws IOException{
        ////vars section
        int number;
        int As,Bs,Cs,Ds,Fs,min,max; //var accumulators
        int total,count; //var accumulators
        double avg;
        int set = 1; //for each line of grades let user know the set

        ////Scanner and PrintWriter streams section
        File file = new File(inInFile);
        Scanner inStream = new Scanner(file); 
        PrintWriter outStream = new PrintWriter(inOutFile);

        while (inStream.hasNextLine()){
            As=Bs=Cs=Ds=Fs=0;//since new line of scores to average
            avg = 0.0;//since new line of scores to average
            number = inStream.nextInt();
            min=max=number;
            total=count=0;
            while(number!=-1){
                if(number<min)
                    min = number;
                if(number>max)
                    max = number;
                count++;
                total+=number;

                //if-else if section to set increment the proper letter grade accumulators
                if(number>=90)
                    As++;
                else if (number>80)
                    Bs++;
                else if(number>=70)
                    Cs++;
                else if (number>60)
                    Ds++;
                else
                    Fs++;
                number = inStream.nextInt();
            }//end inner while

            outStream.println("Set " + set + " of grades calculated");
            set++;
            if (count==0)
                outStream.println("No grades to average\n");
            else{
                outStream.println("Number of As: " + As);
                outStream.println("Number of As: " + Bs);
                outStream.println("Number of As: " + Cs);
                outStream.println("Number of As: " + Ds);
                outStream.println("Number of As: " + Fs);
                outStream.println("The high score was: " + max);
                outStream.println("The low score was: " + min);
                avg = (double)total/count;
                outStream.printf("The avg score is: %.1f\n\n", avg);
            }//end else
        }//end out while for each line
        System.out.println("Grade processing is completed");
        System.out.println("You can retrieve the output file at, "+ inOutFile);
        inStream.close();
        outStream.close();
    }//end processFile()
}//end Grades class
