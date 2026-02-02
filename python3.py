def palin(number):
    real=number
    reverse=0
    while number>0:
        digit=number%10
        reverse=(reverse*10)+digit
        number=number//10
    if real==reverse:
            print("palindrome")
    else :
            print("not a pakindrome")
num=int(input("number:"))
palin(num)        

