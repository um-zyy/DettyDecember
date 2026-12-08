const prompt = require("prompt-sync")();

function splitSentence(sentence){
    let characters = new Array(sentence.length);

    let spaceCount = 0;
    for(let index = 0; index < characters.length; index++){
        characters[index] = sentence.charAt(index);
        if(sentence.charAt(index) === " "){
            spaceCount++;
        }
    }

    let words = new Array(spaceCount + 1);

    let pointer = 0;
    for(let index = 0; index < words.length; index++){
        let letter = "";
        for(let step = pointer; step < characters.length; step++){
            if(characters[pointer] !== " "){
                letter += characters[pointer];
                pointer++;
            }
            else{
                pointer++;
                break;
            }
        }
        words[index] = letter;
    }
    return words;
}


let sentence = prompt("Type a sentence: ");

let result = splitSentence(sentence);

console.log("Separated words:", result);
