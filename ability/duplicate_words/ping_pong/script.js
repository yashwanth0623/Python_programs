const canvas = document.getElementById("gameCanvas");
const ctx = canvas.getContext("2d");
const messageEl = document.getElementById("message");

const paddleWidth = 10;
const paddleHeight = 100;
let paddleSpeed = 7;
let difficultyMultiplier = 1;

let leftY = canvas.height / 2 - paddleHeight / 2;
let rightY = canvas.height / 2 - paddleHeight / 2;

const ball = {
  x: canvas.width / 2,
  y: canvas.height / 2,
  radius: 10,
  dx: 5,
  dy: 5,
};

let leftScore = 0;
let rightScore = 0;
const winningScore = 5;
let gameOver = false;
let keysPressed = {};

function drawPaddle(x, y) {
  ctx.fillStyle = "#0ff";
  ctx.shadowColor = "#0ff";
  ctx.shadowBlur = 10;
  ctx.fillRect(x, y, paddleWidth, paddleHeight);
  ctx.shadowBlur = 0;
}

function drawBall() {
  ctx.beginPath();
  ctx.arc(ball.x, ball.y, ball.radius, 0, Math.PI * 2);
  ctx.fillStyle = "#0ff";
  ctx.shadowColor = "#0ff";
  ctx.shadowBlur = 15;
  ctx.fill();
  ctx.closePath();
  ctx.shadowBlur = 0;
}

function drawNet() {
  for (let i = 0; i < canvas.height; i += 20) {
    ctx.fillStyle = "#0ff";
    ctx.fillRect(canvas.width / 2 - 1, i, 2, 10);
  }
}

function drawScore() {
  ctx.fillStyle = "#0ff";
  ctx.font = "32px Arial";
  ctx.fillText(leftScore, canvas.width / 4, 40);
  ctx.fillText(rightScore, 3 * canvas.width / 4, 40);
}

function resetBall() {
  ball.x = canvas.width / 2;
  ball.y = canvas.height / 2;
  ball.dx = 5 * (Math.random() > 0.5 ? 1 : -1);
  ball.dy = (Math.random() - 0.5) * 10;
}

function showMessage(text) {
  messageEl.textContent = text;
  messageEl.style.display = "block";
}

function restartGame() {
  leftScore = 0;
  rightScore = 0;
  leftY = canvas.height / 2 - paddleHeight / 2;
  rightY = canvas.height / 2 - paddleHeight / 2;
  resetBall();
  difficultyMultiplier = 1;
  paddleSpeed = 7;
  gameOver = false;
  messageEl.style.display = "none";
  gameLoop();
}

function update() {
  if (gameOver) return;

  // Paddle control
  if (keysPressed["w"] && leftY > 0) leftY -= paddleSpeed;
  if (keysPressed["s"] && leftY < canvas.height - paddleHeight) leftY += paddleSpeed;
  if (keysPressed["ArrowUp"] && rightY > 0) rightY -= paddleSpeed;
  if (keysPressed["ArrowDown"] && rightY < canvas.height - paddleHeight) rightY += paddleSpeed;

  // Ball movement
  ball.x += ball.dx;
  ball.y += ball.dy;

  if (ball.y < 0 || ball.y > canvas.height) ball.dy *= -1;

  // Collision with paddles
  if (ball.x - ball.radius < 10 && ball.y > leftY && ball.y < leftY + paddleHeight) {
    ball.dx *= -1;
    let angle = ((ball.y - (leftY + paddleHeight / 2)) / (paddleHeight / 2)) * 5;
    ball.dy = angle;
  }

  if (ball.x + ball.radius > canvas.width - 10 && ball.y > rightY && ball.y < rightY + paddleHeight) {
    ball.dx *= -1;
    let angle = ((ball.y - (rightY + paddleHeight / 2)) / (paddleHeight / 2)) * 5;
    ball.dy = angle;
  }

  // Score
  if (ball.x < 0) {
    rightScore++;
    resetBall();
  }
  if (ball.x > canvas.width) {
    leftScore++;
    resetBall();
  }

  // Win condition
  if (leftScore >= winningScore) {
    showMessage("🎉 LEFT PLAYER WINS!");
    gameOver = true;
    setTimeout(restartGame, 3000);
  }
  if (rightScore >= winningScore) {
    showMessage("🎉 RIGHT PLAYER WINS!");
    gameOver = true;
    setTimeout(restartGame, 3000);
  }
}

function render() {
  ctx.clearRect(0, 0, canvas.width, canvas.height);
  drawNet();
  drawScore();
  drawPaddle(0, leftY);
  drawPaddle(canvas.width - paddleWidth, rightY);
  drawBall();
}

function gameLoop() {
  if (!gameOver) {
    update();
    render();
    requestAnimationFrame(gameLoop);
  }
}

document.addEventListener("keydown", (e) => {
  keysPressed[e.key] = true;
});
document.addEventListener("keyup", (e) => {
  keysPressed[e.key] = false;
});

document.getElementById("difficultyBtn").addEventListener("click", () => {
  ball.dx *= 1.2;
  ball.dy *= 1.2;
  paddleSpeed += 1;
  difficultyMultiplier += 1;
  showMessage("🔥 Difficulty x" + difficultyMultiplier);
  setTimeout(() => (messageEl.style.display = "none"), 1000);
});

gameLoop();
