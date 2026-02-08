print("Even/Odd Counter")
print("")
print("")

user_input = int(input("Enter a number: "))
even_count = 0
odd_count = 0
for i in range (1,user_input + 1):
    if i % 2 == 0:
        even_count += 1
    else:
        odd_count += 1
    
print(f"Even numbers: {even_count}")
print(f"Odd numbers: {odd_count}")
  





