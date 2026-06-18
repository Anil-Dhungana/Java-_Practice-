//Anil Dhungana Student ID- 116292
public class Q1_ColdBox extends Q1_StorageUnit implements Q1_Refrigerated {

    Q1_ColdBox(int id, double capacity){
        super(id, capacity);
    }

    public void adjustTemp(int t){
        System.out.println("Temperature Adjusted To: " + t +  " Degree Celsius");    }
}


