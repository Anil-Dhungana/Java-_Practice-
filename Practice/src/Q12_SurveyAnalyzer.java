//Anil Dhungana Student Id- 116292
import java.util.Random;
public class Q12_SurveyAnalyzer {
    public static void main(String[] args) {
        // 1. Generate 50 survey responses (integers 1 to 5)
        int[] responses = new int[50];
        Random rand = new Random();

        for (int i = 0; i < responses.length; i++) {
            responses[i] = rand.nextInt(5) + 1; // Produces 1-5
        }
        //Frequency Array (Size 6 to accommodate indices 1 through 5)
        int[] freq = new int[6];
        // Counting occurrences
        for (int r : responses) {
            freq[r]++;
        }
        //  Output the results
        System.out.println("Rating | Frequency");
        for (int i = 1; i <= 5; i++) {
            System.out.println ("Rating " + i + ": " + freq[i] + " times");
        }
    }
}
