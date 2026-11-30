import java.io.*;
import java.util.Scanner;
/**
 * SalesAnalysisDemo aims to provide a main method that can perform the action of prompting the user for
 * a directory to the file needed to be assessed, then using methods in SalesAnalysis to carry out essential
 * functions.
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 11/27/2026
 */
public class SalesAnalysisDemo
{
    public static void main(String[] args){
        File fileIn;
        String directIn;
        final String promptIn = "Enter the path to the SalesData.txt file: ";
        
        Scanner keyboard = new Scanner(System.in);
        
        do{
        System.out.print(promptIn);
        directIn = keyboard.nextLine().trim();
        
        //simply used to check is exists.
        fileIn = new File(directIn);
        }while(!fileIn.exists());
        keyboard.close();
        
        SalesAnalysis current = new SalesAnalysis(directIn);
        try
        {
            current.processFile();
        }
        catch (IOException ioe)
        {
            ioe.printStackTrace();
        }
        current.writeOutput();
    }
}