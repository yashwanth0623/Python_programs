import re
def validate(usn):
    Ro=re.compile(r"\d([a-zA-Z]){2}(\d){2}([a-zA-Z]){2}(\d){3}")
    Mo=Ro.search(usn)
    if Mo!=None:
        return "pattern matched"
    return "pattern not matched"
txt=input("Enter USN:")
res=validate(txt)
print(res)