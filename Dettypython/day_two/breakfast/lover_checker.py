def love_checker(first, second):
    first_result = 0
    second_result = 0
    if (first % 2 == 0):
        first_result = 1

    if (second % 2 == 0):
        second_result = 1

    if ( first_result == second_result ):
 
        return "false"
    else:
        return "true"




first_user_input = int(input("Enter the number of petals that he got: "))

second_user_input = int(input("Enter the number of petals that she got: "))

love_result = love_checker(first_user_input,second_user_input)

if (love_result == "true"):
    print("The both of you are in love")

else:
    print("Sadly the both of you are NOT in love")












