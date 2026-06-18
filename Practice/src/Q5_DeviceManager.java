//Anil Dhungana Student Id- 116292
public class Q5_DeviceManager {
    public static void main(String[] args) {
        Q5_ElectronicDevice[] devices = {new Q5_Printer(), new Q5_Scanner()};

        for (Q5_ElectronicDevice d : devices) {
            d.powerOn();
        }
    }
}
