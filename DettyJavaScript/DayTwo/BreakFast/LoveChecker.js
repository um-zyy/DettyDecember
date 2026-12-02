const prompt = require("prompt-sync")();


let firstUserInput = Number(prompt("Enter the number of petals that he got: "));

let secondUserInput = Number(prompt("Enter the number of petals that she got: "));


let loveResult = loveChecker(firstUserInput,secondUserInput);

if (loveResult == true) {
console.log("The both of you are in love");
}
else{
console.log("Sadly the both of you are NOT in love");
}








function loveChecker(first, second) {
let firstResult = 0;
let secondResult = 0;
if (first % 2 == 0) {
firstResult = 1;
}
if (second % 2 == 0) {
secondResult = 1;
}
 if ( firstResult == secondResult ) {
 
 return false;
 }
 else {
 return true;
 }
 }

