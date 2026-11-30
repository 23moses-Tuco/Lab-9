import java.io.*;
import java.util.Scanner;
/**
 * SalesAnalysis aims to set up the framework for assessing the financial data of SalesData.txt
 *
 * @author Moses Mendez
 * @version v1.0
 * @since 11/27/2026
 */
public class SalesAnalysis
{
    double[] weeklyTotal;
    double lineNumber=0;
    String inputFile;
    public static final int WEEKS_IN_MONTH=4;
    /**
     * A constructor for the SalesAnalysis class. note that there is only one since the user
     * will always input a file directory.
     * 
     * @param inFile is a string representing the directory toward the file needed to be assessed.
     */
    public SalesAnalysis(String inFile)
    {
        weeklyTotal = new double[WEEKS_IN_MONTH];
        inputFile = inFile;
    }
    
    /**
     * A method that takes inputFile and reads each line, then calling the private
     * helper method setArrayElement() in order to add the weekly total to the appropriate slot in
     * weeklyTotal[]
     */
    public void processFile() throws IOException
    {
        File fileIn = new File(inputFile);
        Scanner keyIn = new Scanner(fileIn);
        String[] temp;
        while (keyIn.hasNextLine())
        {
            temp = (keyIn.nextLine()).split(",");
            setArrayElement(temp);
        }
        keyIn.close();
    }
    
    /**
     * setArrayElement aims to add the String array to weeklyTotal[] by converting each element to
     * a double first, then increasing line number.
     * 
     * @param inArray is a String array that represents sales of one week.
     */
    private void setArrayElement(String[] inArray)
    {
        double total=0;
        int i = (int) lineNumber;
        
        for(String value: inArray)
        total += Double.parseDouble(value);
        weeklyTotal[i]=total;
        lineNumber++;
    }
    
    /**
     * writeOutput does as implied, producing a formatted document in the terminal with all
     * relevant information like averages and totals.
     */
    public void writeOutput()
    {
        double min, max, dailySales, weeklySales;
        double totalSales=0;
        int minWeek=0;
        int maxWeek=0;
        
        min = weeklyTotal[minWeek];
        max = weeklyTotal[maxWeek];
        
        int i = 0;
        for(double value: weeklyTotal){
            weeklySales = value;
            dailySales = (double)(weeklySales/7);
            
            System.out.printf("%nWeek%d Info:%nTotal Sales: $%,.2f%nAvg Daily Sales for Week: $%,.2f%n",i+1, weeklySales, dailySales);
            if(value>max){
                max = value;
                maxWeek=i+1;
            }
            if(value<min){
                min = value;
                minWeek=i+1;
            }
            i++;
            totalSales+=value;
        }
        
        System.out.printf("%nTotal Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", (double)(totalSales/4));
        System.out.printf("Week%d had the highest amount of sales%n", maxWeek);
        System.out.printf("Week%d had the lowest amount of sales%n", minWeek);
    }
}