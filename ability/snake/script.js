const gameArea = document.getElementById("game-area");
const scoreText = document.getElementById("score");
const highScoreText = document.getElementById("high-score");
const pauseBtn = document.getElementById("pause-btn");
const gameOverMsg = document.getElementById("game-over-message");

const boxSize = 20;
const areaSize = 400;
let snake = [{ x: 200, y: 200 }];
let food = { x: 100, y: 100 };
let direction = "right";
let score = 0;
let highScore = localStorage.getItem("snakeHighScore") || 0;
let gameInterval;
let speed = 50;
let paused = false;

highScoreText.textContent = `High Score: ${highScore}`;

function draw() {
  gameArea.innerHTML = "";

  snake.forEach(segment => {
    const div = document.createElement("div");
    div.style.left = segment.x + "px";
    div.style.top = segment.y + "px";
    div.classList.add("snake");
    gameArea.appendChild(div);
  });

  const foodDiv = document.createElement("div");
  foodDiv.style.left = food.x + "px";
  foodDiv.style.top = food.y + "px";
  foodDiv.classList.add("food");
  gameArea.appendChild(foodDiv);
}

function moveSnake() {
  const head = { ...snake[0] };

  if (direction === "right") head.x += boxSize;
  else if (direction === "left") head.x -= boxSize;
  else if (direction === "up") head.y -= boxSize;
  else if (direction === "down") head.y += boxSize;

  snake.unshift(head);

  if (head.x === food.x && head.y === food.y) {
    score += 10;
    scoreText.textContent = `Score: ${score}`;
    if (score > highScore) {
      highScore = score;
      localStorage.setItem("snakeHighScore", highScore);
      highScoreText.textContent = `High Score: ${highScore}`;
    }
    placeFood();
  } else {
    snake.pop();
  }
}

function placeFood() {
  food.x = Math.floor(Math.random() * (areaSize / boxSize)) * boxSize;
  food.y = Math.floor(Math.random() * (areaSize / boxSize)) * boxSize;
}

function gameOver() {
  clearInterval(gameInterval);
  gameOverMsg.innerHTML = `
    💀 <strong>Game Over!</strong><br>
    You danced with danger and got bit!<br>
    Final Score: ${score}
  `;
}

function checkCollision() {
  const head = snake[0];

  if (head.x < 0 || head.y < 0 || head.x >= areaSize || head.y >= areaSize) {
    gameOver();
    return true;
  }

  for (let i = 1; i < snake.length; i++) {
    if (snake[i].x === head.x && snake[i].y === head.y) {
      gameOver();
      return true;
    }
  }

  return false;
}

function gameLoop() {
  if (paused) return;
  moveSnake();
  if (checkCollision()) return;
  draw();
}

function setDifficulty(newSpeed) {
  clearInterval(gameInterval);
  speed = newSpeed;
  gameInterval = setInterval(gameLoop, speed);
  if (paused) togglePause(); // resume on difficulty change
}

function togglePause() {
  paused = !paused;
  pauseBtn.textContent = paused ? "Resume" : "Pause";
}

document.addEventListener("keydown", e => {
  if (e.key === "ArrowUp" && direction !== "down") direction = "up";
  if (e.key === "ArrowDown" && direction !== "up") direction = "down";
  if (e.key === "ArrowLeft" && direction !== "right") direction = "left";
  if (e.key === "ArrowRight" && direction !== "left") direction = "right";
});

placeFood();
gameInterval = setInterval(gameLoop, speed);
