import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
// Author: Naushad Waqar
// Purpose to analize data
class DataImporter {
    public static void main(String[] args) {
        analyzeData(new File("irisdata.csv"));
    }
     public static int countCommas(File file) {
         int commaCount = 0;

         try (BufferedReader br = new BufferedReader(new FileReader(file))) {
             String line;
             while ((line = br.readLine()) != null) {
                 // count commas in this line
                 for (char c : line.toCharArray()) {
                     if (c == ',') {
                         commaCount++;
                     }
                 }
             }
         } catch (IOException e) {
             e.printStackTrace();
         }

         return commaCount;
     }
     public static double getColumnValue(String line, int index)
     {
        int commaCount = 0;
        int startIndex = 0;
        int endIndex = line.length();
         for (int i = 0; i < line.length(); i++) {
             if (line.charAt(i) == ',') {
                 if (commaCount == index) {
                     endIndex = i; // end of target column
                     break;
                 }
                 commaCount++;
                 if (commaCount == index) {
                     startIndex = i + 1; // start of target column
                 }
             }
         }
         String valueStr = line.substring(startIndex,endIndex);
         return Double.parseDouble(valueStr);
     }
     public static int chooseDataPoint()
     {
         Scanner scan = new Scanner(System.in);
         System.out.println("Choose a column to analyze:");
         System.out.println("1. Sepal Length (cm)");
         System.out.println("2. Sepal Width (cm)");
         System.out.println("3. Petal Length (cm)");
         System.out.println("4. Petal Width (cm)");
         System.out.println();
         return scan.nextInt();
     }
     public static void analyzeData(File file)
     {
            int columnChoice = chooseDataPoint(); // 1-based choice
            int columnIndex = columnChoice -1; // converted to zero base
            double min = Double.MAX_VALUE;
            double max = Double.MIN_VALUE;
            double sum = 0;
            int count = 0;
         try (BufferedReader br = new BufferedReader(new FileReader(file))) {
             String line;

             // Skip header line
             line = br.readLine();

             while ((line = br.readLine()) != null) {
                 double value = getColumnValue(line, columnIndex);
                 // Update min, max, sum
                 if (value < min) min = value;
                 if (value > max) max = value;
                 sum += value;
                 count++;
             }
         } catch (IOException e) {
             e.printStackTrace();
             return;
         }

         // Calculate average
         double average = sum / count;

         // Print statistics
         System.out.println("\nStatistics for column " + columnChoice + ":");
         System.out.println("Minimum: " + min);
         System.out.println("Maximum: " + max);
         System.out.println("Average: " + average);

     }




}