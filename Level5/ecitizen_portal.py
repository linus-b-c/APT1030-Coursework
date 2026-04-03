# Level 5: Python Integrated Portal

def calculate_tax(amount):
    return amount * 0.15

def run_portal():
    print("--- Welcome to eCitizen Kenya ---")
    user = input("Enter Username: ")
    pas = input("Enter Password: ")

    if user == "adminKE" and pas == "254Secure":
        print("\nLogin Successful!")
        member_id = 1001
        balance = 50000.0
        
        print(f"User ID: {member_id} | Current Balance: KES {balance}")
        
        # Calculate Tax using the function
        tax = calculate_tax(balance)
        print(f"Service Tax Due: KES {tax}")
        
        # Logic check
        if tax > 5000:
            print("Status: High Tax Bracket")
    else:
        print("Access Denied.")

run_portal()