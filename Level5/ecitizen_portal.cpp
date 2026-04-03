#include <iostream>
#include <string>
using namespace std;

double calculateTax(double amount) {
    return amount * 0.15;
}

int main() {
    string u, p;
    cout << "--- eCitizen C++ Portal ---" << endl;
    cout << "Username: "; cin >> u;
    cout << "Password: "; cin >> p;

    if (u == "adminKE" && p == "254Secure") {
        double balance = 50000.0;
        cout << "Access Granted. Balance: KES " << balance << endl;
        cout << "Tax Amount: KES " << calculateTax(balance) << endl;
    } else {
        cout << "Invalid Login." << endl;
    }
    return 0;
}