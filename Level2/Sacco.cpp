#include <iostream>
#include <string>
using namespace std;

int main() {
    string memberName = "Linus";
    int memberId = 1001;
    double contribution = 5000.75;

    cout << "Member: " << memberName << " (ID: " << memberId << ")" << endl;
    cout << "Contribution: KES " << contribution << endl;

    // Like Java, C++ will not allow this:
    // contribution = "Five Thousand"; 

    return 0;
}