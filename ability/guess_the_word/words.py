import random

# List of words with hints
words_with_hints = [
    ("python", "A popular programming language"),
    ("hangman", "A classic word guessing game"),
    ("developer", "A person who writes code"),
    ("challenge", "Something that tests your ability"),
    ("keyboard", "You type with it"),
]

def reveal_random_letter(word, guessed):
    unrevealed_indices = [i for i, letter in enumerate(guessed) if letter == "_"]
    if unrevealed_indices:
        i = random.choice(unrevealed_indices)
        guessed[i] = word[i]

def guess_the_word():
    word, hint = random.choice(words_with_hints)
    guessed = ["_"] * len(word)
    attempts = 6
    guessed_letters = []

    print("🎮 Welcome to the 'Guess the Word' Game!")
    print("Hint:", hint)
    print("You have", attempts, "wrong attempts. A letter will be revealed each turn.")

    while attempts > 0 and "_" in guessed:
        print("\nWord: " + " ".join(guessed))
        guess = input("Guess a letter: ").lower()

        # Reveal a random letter every turn
        reveal_random_letter(word, guessed)

        if not guess.isalpha() or len(guess) != 1:
            print("⚠️ Please enter a single valid letter.")
            continue

        if guess in guessed_letters:
            print("🔁 You've already guessed that letter.")
            continue

        guessed_letters.append(guess)

        if guess in word:
            print("✅ Good guess!")
            for i, letter in enumerate(word):
                if letter == guess:
                    guessed[i] = guess
        else:
            print("❌ Wrong guess.")
            attempts -= 1
            print(f"Attempts left: {attempts}")

    print("\nFinal word: " + " ".join(guessed))
    if "_" not in guessed:
        print("🎉 Congratulations! You guessed the word:", word)
    else:
        print("💀 Game over! The word was:", word)

# Run the game
guess_the_word()
