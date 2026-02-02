def interchange(number,d1,d2):
    str_num=str(number)
    final=''
    for char in str_num:
        if char==d1:
            final+=d2
        elif char==d2:
            final+=d1
        else:
            final+=char
    return int(final)
num=int(input("number:"))
d1=(input("number:"))
d2=(input("number:"))
if len(str(d1))!=1 or len(str(d2))!=1 or str(d1) not in str(num) or str(d1) not in str(num):
    print("invalid")
else:
   final= interchange(num,d1,d2)
   print(final)