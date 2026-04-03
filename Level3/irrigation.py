# Level 3: Python (Selection & Iteration)
sensor_readings = [25, 45, 10, 85, 30] # Simulated moisture percentages

print("--- Smart Irrigation System (Python) ---")

for moisture in sensor_readings:
    print(f"Sensor Reading: {moisture}%")
    
    if moisture < 30:
        print("Status: LOW MOISTURE - Turning Pump ON")
    elif moisture > 70:
        print("Status: HIGH MOISTURE - Turning Pump OFF")
    else:
        print("Status: MOISTURE OK - System Standby")
    print("-" * 20)