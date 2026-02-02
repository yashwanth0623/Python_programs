import re
def matchpattern(text):
    ph_pattern=re.compile(r"\+91\d\d\d\d\d\d\d\d\d\d")
    email_pattern = re.compile(r'''([a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+(\.[a-zA-Z]{2,4}))''')
    phones =ph_pattern.findall(text)
    emails =email_pattern.findall(text)
    return phones, emails
text=input("Enter your text:")
phones, emails = matchpattern(text) 
print("Phone numbers found:", phones) 
print("Email addresses found:", emails) 