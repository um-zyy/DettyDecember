function filterRepeats(numbers){
    let seen = new Array(numbers.length);
    let count0 = 1;
    let filled = 0;
    for(let outer = 0; outer < numbers.length; outer++){
        for(let inner = 0; inner < numbers.length; inner++){
 
            if(seen[inner] === numbers[outer]){
                break;
            }
            if(inner === seen.length - 1){
                seen[filled] = numbers[outer];
                filled++;
            }
        }
    }
    console.log("Working array (before trimming):", seen);

    let cleanList = new Array(filled);

    for(let index = 0; index < cleanList.length; index++){
        cleanList[index] = seen[index];
    }
    return cleanList;
}

let sample = [5, 7, 7, 2, 5, 9, 9, 2, 4, 4,0];

let answer = filterRepeats(sample);

console.log("List without repeats:", answer);
