#include <iostream>
using namespace std;

int main() {
    int age;
    cout << "Enter your age: ";
    cin >> age;

    if (cin.fail()) {
        cout << "Fatal Error: Invalid age input." << endl;
    } else {
        cout << "Age recorded: " << age << endl;
    }
    return 0;
}