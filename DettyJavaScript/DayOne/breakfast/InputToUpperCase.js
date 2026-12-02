function toUpperCase (name){
let lowerCase = ['a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z',' '];
let upperCase = ['A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z',' '];
let result = "";
let indexLower = -1;
let indexUpper = -1;
for(inputValue of name) {
   for(lowerCaseValue of lowerCase) {
         indexLower += 1;
        if (inputValue == lowerCaseValue) {
            result += upperCase[indexLower];
            indexLower = -1;
            break;
            }
        }
   for(upperCaseValue of upperCase) {
    indexUpper += 1;
        if (inputValue == upperCaseValue) {
            result += inputValue;
            indexUpper = -1;
            }
        }
    let index = indexUpper + indexLower;
        if ( index >= 52)
            result += inputValue;
    indexLower = -1;
    indexUpper = -1;
    
    }
    return result;
}




const prompt = require("prompt-sync")();
let name = prompt("Enter your name: ");
console.log(toUpperCase(name));
