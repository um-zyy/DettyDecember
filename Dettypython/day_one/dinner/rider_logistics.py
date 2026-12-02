def payment_calculator (user_input) :
    base_pay = 5000
    total_pay = 0

    if (user_input < 0 or user_input > 100):
        print("Invalid Input")
    elif (user_input >= 70):
        total_pay = (user_input * 500) + base_pay
    elif (user_input >= 60 and user_input <= 69 ):
        total_pay = (userInput * 250) + base_pay
    elif (user_input >= 50 and userInput <= 59 ):
        total_pay = (user_input * 200) + base_pay
    elif ( user_input < 50 ) :
        total_pay = (user_input * 160) + base_pay

    return ("Your total pay for delivering " + user_input + " packages is "+total_pay )
    
    
    
    
user_input = int(input("How many packages were you able to deliver: "))
result = payment_calculator(user_input)
print(result)

