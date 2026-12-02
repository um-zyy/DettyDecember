print("Welcome to my Number Game.")
user_choice = input("Do you wish to play (yes/no): ")
correct_guess = 60
if (user_choice == "yes"): 
    while (user_choice == "yes"):
        user_guess = int(input("Try to guess the correct number(the game wont stop till you guess the right number): "))
        if (correct_guess == user_guess):
            print("Congratulations you have guessed the correct number.")
            break
        else:
            difference_in_guesses = user_guess - correct_guess
            if (difference_in_guesses > 0 ):
                print("Your guess is too high")
            else:
                print("Your guess is too low")
elif (user_choice == "no"):
    print("Alright nigga")
elif (user_choice != "no"):
    print("Invalid start command")
print("Thank you for playing")

