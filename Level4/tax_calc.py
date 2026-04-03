# Level 4: Python (Functions & Scope)

def calculate_tax(income):
    tax_rate = 0.15
    tax_amount = income * tax_rate
    return tax_amount

# Main program logic
salary = 50000.0
payable_tax = calculate_tax(salary)

print(f"Salary: KES {salary}")
print(f"Tax Due (15%): KES {payable_tax}")

# Scope Experiment: 
# print(tax_rate) # This would cause an error because tax_rate is local to the function.