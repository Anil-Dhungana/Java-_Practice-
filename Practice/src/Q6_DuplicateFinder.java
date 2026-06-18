//Anil Dhungana Student ID- 116292
import java.util.ArrayList;
import java.util.Arrays;

public class Q6_DuplicateFinder {
    public static void main(String[] args) {
        //Initialize the array
        ArrayList<String> guests = new ArrayList<>(Arrays.asList("Pratyush", "Saurav", "Sonik", "Pratyush", "Surat", "Saurav"));
        System.out.println("Duplicate guests:");

        for (int i = 0; i < guests.size(); i++) {
            for (int j = i + 1; j < guests.size(); j++) {
                // compare two names
                if (guests.get(i).equals(guests.get(j))) {
                    //print the duplicate names
                    System.out.println(guests.get(i));
                    break;
                }
            }
        }
    }
}