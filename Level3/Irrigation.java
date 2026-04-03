package Level3;

public class Irrigation {
    public static void main(String[] args) {
        int[] sensorReadings = {25, 45, 10, 85, 30};

        System.out.println("--- Smart Irrigation System (Java) ---");

        for (int moisture : sensorReadings) {
            System.out.println("Sensor Reading: " + moisture + "%");

            if (moisture < 30) {
                System.out.println("Status: LOW MOISTURE - Turning Pump ON");
            } else if (moisture > 70) {
                System.out.println("Status: HIGH MOISTURE - Turning Pump OFF");
            } else {
                System.out.println("Status: MOISTURE OK - System Standby");
            }
            System.out.println("--------------------");
        }
    }
}