current_balance = 1000

while (True):
    user_choice = int(input("""
	********** Welcome to First Bank Of Nigeria **********
                  The following are the list of functions available for you to perform
                  1. Check Balance.
                  2. Withdraw Balance.
                  3. Deposit
                  4. Exit.
              Enter the corresponding number option to access it:  """));
            
    match (user_choice ):
        case 1 :
            print("""
                  ********** Welcome to Check Balance **********
                  Your avaliable balance is:  """ , current_balance );
            continue
        case 2  :

            user_withdrawal = int(input("""
                  ********** Welcome to Withdraw Balance **********
                  How much do you wish to withdraw:   """));
            current_balance -= user_withdrawal
            if (current_balance >= 0):
                print("Congratulations on a successful withdrawal")
                continue
            else :
                print("Unable to complete withdrawal action(Insufficient balance)")
                current_balance += user_withdrawal
                continue
        case 3 :
            user_deposit = int(input("""
                  ********** Welcome to Deposit **********
                  How much do you wish to Deposit:   """))
            current_balance += userDeposit
            print("Congratulations on a successful withdrawal")
            continue
        case 4:
            break
            
        case default:
            print("Invalid input")
            continue
               
    if (user_choice == 4):
        break

print("Thank you for using us")

