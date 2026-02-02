const choices = ['rock', 'paper', 'scissors'];
const userScoreSpan = document.getElementById("user-score");
const computerScoreSpan = document.getElementById("computer-score");
const resultText = document.getElementById("result-text");

let userScore = 0;
let computerScore = 0;

document.querySelectorAll(".choice").forEach(button => {
  button.addEventListener("click", () => {
    const userChoice = button.getAttribute("data-choice");
    playRound(userChoice);
  });
});

function getComputerChoice() {
  const randomIndex = Math.floor(Math.random() * 3);
  return choices[randomIndex];
}

function playRound(userChoice) {
  const computerChoice = getComputerChoice();
  let result = '';

  if (userChoice === computerChoice) {
    result = `It's a draw! You both chose ${userChoice}.`;
  } else if (
    (userChoice === "rock" && computerChoice === "scissors") ||
    (userChoice === "paper" && computerChoice === "rock") ||
    (userChoice === "scissors" && computerChoice === "paper")
  ) {
    userScore++;
    result = `You win! ${userChoice} beats ${computerChoice}.`;
  } else {
    computerScore++;
    result = `You lose! ${computerChoice} beats ${userChoice}.`;
  }

  userScoreSpan.textContent = userScore;
  computerScoreSpan.textContent = computerScore;

  // Animate result
  resultText.style.animation = 'none';
  void resultText.offsetWidth; // reflow trick
  resultText.style.animation = 'fadeIn 0.8s ease forwards';
  resultText.textContent = result;
}
