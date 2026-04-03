#include <iostream>
#include <fstream>
using namespace std;

int main() {
    ofstream myFile("receipt.txt");
    if (myFile.is_open()) {
        myFile << "C++ eCitizen Receipt\n";
        myFile << "Transaction: Approved\n";
        myFile.close();
        cout << "Receipt generated in folder." << endl;
    }
    return 0;
}