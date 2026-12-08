const prompt = require("prompt-sync")();
let text = prompt("Type a word or sentence: ");  

let arraySize = 0;
if(text.length % 2 === 0){
    arraySize = text.length / 2;
}
else{
    arraySize = Math.floor(text.length / 2) + 1;  
}

let evenChars = new Array(arraySize);

let filled = 0;
for(let spot = 0; spot < text.length; spot++){
    if(spot % 2 === 0){
        evenChars[filled] = text.charAt(spot);
        filled++;
    }
}

console.log("Characters at even positions are: ", evenChars);
