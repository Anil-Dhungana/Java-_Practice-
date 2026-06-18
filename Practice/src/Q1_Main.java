//Anil Dhungana Student ID- 116292
public class Q1_Main {
    static void main(String[] args) {

        //creating object
        Q1_ColdBox cold = new Q1_ColdBox(101, 1000);

        //print the result
        System.out.println("Storage Unit Id: " +cold.id);
        System.out.println("Storage Unit Capacity: " +cold.capacity);

        //calling objects
         cold.adjustTemp(12);

    }
}
