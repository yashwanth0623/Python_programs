def getdetails():
    name=input("Enter student name:")
    usn=input("Enter student usn:")
    marks=[]
    for i in range(1,4):
        mark=int(input(f"Enter marks of subject{i}"))
        marks.append(mark)
    total=sum(marks)
    percentage=(total/300)*100
    print("Student deatls\n")
    print(f"name:{name}")
    print(f"usn:{usn}")
    print(f"total:{total:.2f}")
    print(f"percentage:{percentage:.2f}%")
getdetails()