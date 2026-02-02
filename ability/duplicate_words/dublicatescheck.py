import re

def find_duplicate_words(text):
    words = re.findall(r'\b\w+\b', text.lower())
    seen = set()
    duplicates = set()

    for word in words:
        if word in seen:
            duplicates.add(word)
        else:
            seen.add(word)

    return duplicates

def find_duplicate_phrases(text, n=2):
    words = re.findall(r'\b\w+\b', text.lower())
    phrases = [' '.join(words[i:i+n]) for i in range(len(words) - n + 1)]

    seen = set()
    duplicates = set()

    for phrase in phrases:
        if phrase in seen:
            duplicates.add(phrase)
        else:
            seen.add(phrase)

    return duplicates

# 🚀 Take input from the user
user_text = input("Enter your text: ")

# 🔍 Check for duplicate words
word_dups = find_duplicate_words(user_text)
phrase_dups = find_duplicate_phrases(user_text, n=2)

# 🖨️ Print results
if word_dups:
    print("\nDuplicate words found:", ', '.join(sorted(word_dups)))
else:
    print("\nNo duplicate words found.")

if phrase_dups:
    print("Duplicate 2-word phrases found:", ', '.join(sorted(phrase_dups)))
else:
    print("No duplicate 2-word phrases found.")
