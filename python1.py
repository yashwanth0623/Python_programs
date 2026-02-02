def separate_digits(number):
    digits=[]
    while number> 0:
        digit = number %10
        digits.insert(0,digit)
        number=number//10
    return digits
num=int(input("Enter the number:"))
digits=separate_digits(num)
for digit in digits:
    print(digit,end=" ")
    

