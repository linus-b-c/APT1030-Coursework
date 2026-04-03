#include <iostream>
#include <iomanip> // For formatting decimals
using namespace std;

// Function definition
double calculateTax(double income) {
    double taxRate = 0.15;
    return income * taxRate;
}

int main() {
    double salary = 50000.0;
    double payableTax = calculateTax(salary);

    cout << fixed << setprecision(2); // Makes it look like currency
    cout << "Salary: KES " << salary << endl;
    cout << "Tax Due (15%): KES " << payableTax << endl;

    return 0;
}