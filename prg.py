import re
email_pattern = re.compile(r'''([a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+(\.[a-zA-Z]{2,4}))''')
txt="yash@gmail.com,1245yash@gat.ac.in"
Mo=email_pattern.findall(txt)
print(Mo)