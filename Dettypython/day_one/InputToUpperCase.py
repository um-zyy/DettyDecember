def uppercase (user_input):
    
    coverted_case = "";
    lower_case = ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z']
    upper_case = ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z']
    
    for letter in user_input:
        for index in range (0,len(lower_case)):
            if letter == lower_case[index]:
                coverted_case += upper_case[index]
                break
            if index == len(lower_case)-1:       
                coverted_case += letter;
    return coverted_case;
   
   
   
user_input = input ("ENTER ANY WORDS OF YOUR CHOICE: ");
print (uppercase(user_input));
