let total = 0;
for(let num = 1; num < 101; num++){
    if(num % 5 === 0){
        total += num;
    }
}
console.log("Total of all multiples of 5 between 1 and 100: " + total);
