userChoice = 0
result = ""

while userChoice != 22:
    userInput = int(input("Enter any digits between 1 and 15: "))

    if userInput >= 1 and userInput <= 15:
        for count in range(1, userInput + 1):
            result += "*"

        result += "\n"

    else:
        print("Invalid input.\nTry again!")
        continue

    userChoice = int(input("Do you wish to try again (press only 22 to end): "))

print(result)
