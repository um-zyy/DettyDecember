const prompt = require("prompt-sync")();

let userChoice = 0;
let result = "";

    while (userChoice != 22) {

        let userInput = Number(prompt("Enter any digits between 1 and 15: "));

        if (userInput >= 1 && userInput <= 15) {

            for (let count = 1; count <= userInput; count++) {
                result += "*";
            }

            result += "\n";

        }

        else {
            console.log("Invalid input.\nTry again!");
            continue;
        }

        userChoice = prompt("Do you wish to try again (press only 22 to end): ");

    }

    console.log(result);
