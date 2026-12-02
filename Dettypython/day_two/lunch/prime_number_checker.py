user_input = int(input("Enter any random number: "))
prime_checker = 0
count = 1
print(1)
while (count<=user_input):
    prime_checker = 0
    counter = 1
    while (counter<= count):
        if(count % counter == 0):
            prime_checker += 1
        counter += 1
    if (prime_checker == 2):
        print(count)
    count += 1
