# Level 1: Python Implementation
username_stored = "adminKE"
password_stored = "254Secure"

user_input = input("Enter Username: ")
pass_input = input("Enter Password: ")

if user_input == username_stored and pass_input == password_stored:
    print("Access Granted")
else:
    print("Invalid Credentials")