function flipArray(items){
    for(let index = 0; index < Math.floor(items.length / 2); index++){ 
        let temp = items[index];

        items[index] = items[items.length - 1 - index];
        items[items.length - 1 - index] = temp;
    }
    return items;
}

let bundle = [15, 80, 3, 420, 66];

let flipped = flipArray(bundle);
console.log("Flipped array:", flipped);
