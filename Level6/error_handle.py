try:
    amount = float(input("Enter contribution amount: "))
    print(f"Success! Amount recorded: {amount}")
except ValueError:
    print("Error: Please enter a valid number, not text.")