import random

list = [1, 2, 3,4 ,5 ,6 ,7 ,8 ,9 ,10 ,11 ,12 ,13 ,14 ,15 ,16 ,17 ,18 ,19 ,20]

random_choice = random.choice(list)

Guess = 3
for i in range(Guess):
    ask_user_for_input = int(input("Give your answer: "))
    
    if Guess == random_choice :
        print("You win!")
        break
    else:
        print("You are wrong")
        Guess -= 1
        if Guess > 0:
            print(f"You have {Guess} lives left")
        else:
            print(f"Game over! The number was {random_choice}")


    
    

