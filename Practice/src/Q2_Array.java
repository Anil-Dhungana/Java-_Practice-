//Anil Dungana Student Id- 116292
import java.util.ArrayList;
import java.util.Scanner;

public class Q2_Array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Creating array list
        ArrayList<Integer> scores = new ArrayList<>();

        System.out.print("How many exam scores do you want to enter? ");
        int count = input.nextInt();
     //using loop
        for (int i = 0; i < count; i++) {
            System.out.print("Enter score " + (i + 1) + ": ");
            scores.add(input.nextInt());
        }
     //print the grade of the students
        System.out.println("\n--- Grade Results ---");

        for (int score : scores) {
            System.out.print("Score " + score + ": ");
            if (score >= 90) System.out.println("Distinction");
            else if (score >= 40) System.out.println("Pass");
            else System.out.println("Fail");
        }
        input.close();
    }
}