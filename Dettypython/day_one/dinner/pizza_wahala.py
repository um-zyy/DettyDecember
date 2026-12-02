user_input = int(input("Enter the number of guests: "))
sapa_size = 4
small_money = 6
big_boys = 8
odogwu = 12

number_of_boxes = 0
slices_remaining = 0
price = 0

user_choice = int(input("""
                          --Enter Type of Pizza--
                         1. Sapa Size
                         2. Small Money
                         3. Big Boys
                         4. Odogwu
      
                        Which type would you prefer: """))

match user_choice:
    case 1:
        if (user_input % sapa_size == 0):
            number_of_boxes = user_input / sapa_size
        else:
            number_of_boxes = (user_input // sapa_size) + 1
            
        slices_remaining  = (number_of_boxes * sapa_size) - user_input
        price = number_of_boxes * 2500

    case 2:
        if (user_input % small_money == 0):
            number_of_boxes = user_input / small_money
        else:
            number_of_boxes = (user_input // small_money) + 1
            
        slices_remaining  = (number_of_boxes * small_money) - user_input
        price = number_of_boxes * 2900

    case 3:
        if (user_input % big_boys == 0):
            number_of_boxes = user_input / big_boys
        else:
            number_of_boxes = (user_input // big_boys) + 1
            
        slices_remaining  = (number_of_boxes * big_boys) - user_input
        price = number_of_boxes * 4000
        
    case 4:
        if (user_input % odogwu == 0):
            number_of_boxes = user_input / odogwu
        else:
            number_of_boxes = (user_input // odogwu) + 1
            
        slices_remaining  = (number_of_boxes * odogwu) - user_input
        price = number_of_boxes * 5200
    case _:
        print("Invalid input")
        

print(f"The number of pizza boxes that would be bought is {number_of_boxes}")
print(f"The number of remaining slices would be {slices_remaining}")
print(f"The total price is {price}")
