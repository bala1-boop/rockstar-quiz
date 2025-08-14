const startBtn = document.getElementById('start-btn');
const restartBtn = document.getElementById('restart-btn');
const nextBtn = document.getElementById('next-btn');
const startCard = document.getElementById('start-card');
const quizCard = document.getElementById('quiz-card');
const resultCard = document.getElementById('result-card');
const questionText = document.getElementById('question-text');
const optionsList = document.getElementById('options');
const answerForm = document.getElementById('answer-form');
const answerInput = document.getElementById('answer-input');
const feedback = document.getElementById('feedback');
const progress = document.getElementById('progress');
const scoreEl = document.getElementById('score');
const finalScore = document.getElementById('final-score');
const finalMessage = document.getElementById('final-message');

document.getElementById('year').textContent = new Date().getFullYear();

let questions = [];
let current = 0;
let score = 0;

async function loadQuestions() {
  const res = await fetch('/api/quiz');
  questions = await res.json();
}

function renderQuestion() {
  const q = questions[current];
  progress.textContent = `Question ${current + 1} of ${questions.length}`;
  questionText.textContent = q.text;
  optionsList.innerHTML = '';
  ['A','B','C','D'].forEach(letter => {
    const li = document.createElement('li');
    li.textContent = `${letter}. ${q.options[letter]}`;
    optionsList.appendChild(li);
  });
  feedback.textContent = '';
  feedback.className = 'feedback';
  answerInput.value = '';
  answerInput.focus();
  nextBtn.classList.add('hidden');
}

function performanceMessage(points) {
  if (points >= 9) return 'Excellent! 🏆';
  if (points >= 7) return 'Great job! 🎉';
  if (points >= 5) return 'Good effort! 👍';
  return 'Try again! 🌱';
}

answerForm.addEventListener('submit', async (e) => {
  e.preventDefault();
  const choice = (answerInput.value || '').trim().toUpperCase();
  if (!['A','B','C','D'].includes(choice)) {
    feedback.textContent = 'Please enter A, B, C, or D.';
    feedback.className = 'feedback incorrect';
    return;
  }
  const q = questions[current];
  const res = await fetch('/api/quiz/answer', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ questionId: q.id, selected: choice })
  });
  const data = await res.json();

  if (data.correct) {
    feedback.textContent = 'Correct! ✅';
    feedback.className = 'feedback correct';
    score++;
  } else {
    feedback.textContent = `Incorrect. The correct answer is ${data.correctOption}.`;
    feedback.className = 'feedback incorrect';
  }
  scoreEl.textContent = `Score: ${score}`;
  nextBtn.classList.remove('hidden');
});

nextBtn.addEventListener('click', () => {
  current++;
  if (current < questions.length) {
    renderQuestion();
  } else {
    endQuiz();
  }
});

function startQuiz() {
  current = 0; score = 0;
  scoreEl.textContent = 'Score: 0';
  startCard.classList.add('hidden');
  resultCard.classList.add('hidden');
  quizCard.classList.remove('hidden');
  renderQuestion();
}

function endQuiz() {
  quizCard.classList.add('hidden');
  resultCard.classList.remove('hidden');
  finalScore.textContent = `Your total score: ${score} / ${questions.length}`;
  finalMessage.textContent = performanceMessage(score);
}

startBtn.addEventListener('click', async () => {
  await loadQuestions();
  startQuiz();
});

restartBtn.addEventListener('click', () => {
  startCard.classList.remove('hidden');
  resultCard.classList.add('hidden');
});
