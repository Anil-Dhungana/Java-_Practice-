//Anil Dhungana Student Id- 116292
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Q9_LogReader {
    static void main(String[] args) {
        //initializing an array list
        ArrayList<String> list = new ArrayList<>();

        //try-catch block
        try {
            File file = new File ("server.log");
            Scanner input = new Scanner(file);

            //using a loop
            while (input.hasNextLine()) {
                String line = input.nextLine();
                if (line.contains ("ERROR")) {
                    list.add(line);
                }
            }
            input.close();
         //print that application is confirmed
            System.out.println("File processed successfully!");
            System.out.println("Results: " + list);
        }
        catch (Exception e) {
            System.out.println("Error: 'server.log' file not found!");
        }

    }
}
