const prompt = require("prompt-sync")();

console.log("Welcome to my Number Game.");
let userChoice = prompt("Do you wish to play (yes/no): ");
let correctGuess = 60;

if (userChoice == "yes") {

  while (userChoice == "yes") {
  
    let userGuess = Number(prompt("Try to guess the correct number(the game wont stop till you guess the right number): "));
    
    if (correctGuess == userGuess) {
      console.log("Congratulations you have guessed the correct number.");
      break;
      }
    else {
        let differenceInGuesses = userGuess - correctGuess;
        if (differenceInGuesses > 0 ) {
            console.log("Your guess is too high");
            }
        else {
            console.log("Your guess is too low");
            }
            }
    }
    }
else {
  console.log("Invalid start command");
  }
  console.log("Thank you for playing");

