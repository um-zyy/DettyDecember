
const prompt = require("prompt-sync")();

let userInput = Number(prompt("Enter Number of guests: "));

let sapaSize = 4;
let smallMoney = 6;
let bigBoys = 8;
let odogwu = 12;

let numberOfBoxes = 0;
let slicesRemaining = 0;
let price = 0;

console.log(
    "--Enter Type of Pizza--" +
    "\n1. Sapa Size" +
    "\n2. Small Money" +
    "\n3. Big Boys" +
    "\n4. Odogwu"
);

let choice = Number(prompt("Enter your Choice: "));

switch (choice) {
    case 1:
        if (userInput % sapaSize == 0) {
            numberOfBoxes = userInput / sapaSize;
            }
        else {
            numberOfBoxes = (Math.floor(userInput/sapaSize)) + 1;
            
        slicesRemaining  = (numberOfBoxes * sapaSize) - userInput;
        price = numberOfBoxes * 2500;
        }
        break;

    case 2:
        if (userInput % smallMoney == 0){
            number_of_boxes = userInput / smallMoney;
            }
        else{
            number_of_boxes = (Math.floor(userInput/smallMoney)) + 1
            
        slicesRemaining  = (numberOfBoxes * smallMoney) - userInput
        price = numberOfBoxes * 2900
        }
        break;
        
    case 3:
        if (userInput % bigBoys == 0){
            numberOfBoxes = userInput / bigBoys
            }
        else{
            numberOfBoxes = (Math.floor(userInput/bigBoys)) + 1
            
        slicesRemaining  = (numberOfBoxes * bigBoys) - userInput
        price = numberOfBoxes * 4000
        }
        break;

    case 4:
        if (userInput % odogwu == 0){
            numberOfBoxes = userInput / odogwu
            }
        else{
            numberOfBoxes = (Math.floor(userInput/odogwu)) + 1
            
        slicesRemaining  = (numberOfBoxes * odogwu) - userInput
        price = numberOfBoxes * 5200
        }
        break;

    default:
        console.log("Invalid input");
}

if (choice >= 1 && choice <= 4) {
    console.log(
        `\nThe Amount of boxes of pizza that should be bought is ${numberOfBoxes}` +
        `\nThe remaining slices would be ${slicesRemaining}` +
        `\nThe total price is ${price}`
    );
}
