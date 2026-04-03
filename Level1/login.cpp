#include <iostream>
#include <string>
using namespace std;

int main() {
    string userStored = "adminKE";
    string passStored = "254Secure";
    string u, p;

    cout << "Enter Username: ";
    cin >> u;
    cout << "Enter Password: ";
    cin >> p;

    if (u == userStored && p == passStored) {
        cout << "Access Granted" << endl;
    } else {
        cout << "Invalid Credentials" << endl;
    }
    return 0;
}