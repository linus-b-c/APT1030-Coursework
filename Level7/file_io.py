with open("receipt.txt", "w") as f:
    f.write("eCitizen Transaction Receipt\n")
    f.write("Amount: KES 5000\n")
    f.write("Status: Paid\n")
print("Receipt saved to receipt.txt")