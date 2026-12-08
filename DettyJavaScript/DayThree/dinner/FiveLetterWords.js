const prompt =  require("prompt-sync")();
let sentence = prompt("Type a sentence: ");
let letters = new Array(sentence.length);

for(let index = 0; index < letters.length; index++){
    letters[index] = sentence.charAt(index);
}
console.log("Characters in the sentence:", letters);

let longWordCount = 0;
let wordLength = 0;
for(let index = 0; index < letters.length; index++){
    if(letters[index] !== " "){
        wordLength++;
    }
    else{
        if(wordLength >= 5){
            longWordCount++;
        }
        wordLength = 0;
    }
}
console.log("Number of words with 5 or more letters: " + longWordCount);
