const prompt = require("prompt-sync")();


let userInput = Number(prompt("Enter any random number: "));
let primeChecker = 0;

for (let count = 1; count<=userInput; count++) {
  primeChecker = 0;
  for (let counter = 1; counter<= count; counter++) {
    if (count % counter == 0) {
        primeChecker += 1;
        }

        }
  if (primeChecker == 2) {
  console.log(count);
  }
}

