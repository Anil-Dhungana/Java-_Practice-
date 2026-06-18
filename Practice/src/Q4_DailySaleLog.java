//Anil Dhungana Student ID - 116292
import java.io.FileWriter;
import java.io.PrintWriter;

public class Q4_DailySaleLog {
    public static void main(String[] args) {

        // Creating an array with 7 days of sales numbers
        double[] sales = {150.50, 220.00, 85.75, 400.20, 310.00, 180.45, 95.10};

        // Creating a PrintWriter wrapper around FileWriter for easier writing
        try (PrintWriter pw = new PrintWriter(new FileWriter("weekly_sales.txt"))) {
            for (double s : sales) {
                // println automatically converts the double to a string and adds a new line
                pw.println(s);
            }
            System.out.println("Data saved successfully.");
        }
        catch (Exception e) {
            System.out.println("An error occurred: " + e);
        }
    }
}
