import java.io.*;
import java.util.Scanner;
/**
 * Write a description of class SalesAnalysisDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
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