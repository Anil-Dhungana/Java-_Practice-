//Anil Dhungana Student Id- 116292
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Q14_ConfigLoader {
    private static final String FileName = "config.txt";
    public static void main(String[] args) {
        try {
            // Attempt to load existing configuration
            readConfig();
        } catch (FileNotFoundException e) {
            // If file is missing, handle the exception by creating a default one
            System.out.println("\nConfig file not found. Creating default configuration...");
            createDefaultConfig();
        }
    }

    // Method to read the file
    public static void readConfig() throws FileNotFoundException {
        Scanner input = new Scanner(new File(FileName));
        System.out.println("Configuration settings:");
        // Loop continuously prints configuration key-value properties
        while (input.hasNextLine()) {
            System.out.println("  " + input.nextLine());
        }
        input.close();
    }

    // Method to create the file if missing
    public static void createDefaultConfig() {
        try (PrintWriter writer = new PrintWriter(FileName)) {
            writer.println("theme= dark");
            writer.println("resolution= 1920x1080");
            writer.println("notifications= enabled");
            System.out.println("\nDefault configuration successfully created in '" + FileName + "'.");
        } catch (Exception e) {
            System.out.println("\nCritical Error: Unable to create default config file.");
        }
    }
}
