#include <iostream>
using namespace std;

int main() {
    int sensorReadings[] = {25, 45, 10, 85, 30};

    cout << "--- Smart Irrigation System (C++) ---" << endl;

    // Loop through the 5 readings
    for (int i = 0; i < 5; i++) {
        int moisture = sensorReadings[i];
        cout << "Sensor Reading: " << moisture << "%" << endl;

        if (moisture < 30) {
            cout << "Status: LOW MOISTURE - Turning Pump ON" << endl;
        } else if (moisture > 70) {
            cout << "Status: HIGH MOISTURE - Turning Pump OFF" << endl;
        } else {
            cout << "Status: MOISTURE OK - System Standby" << endl;
        }
        cout << "--------------------" << endl;
    }
    return 0;
}