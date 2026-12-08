let previous = 0;
let current = 1;

console.log("Fibonacci numbers below 100:");
console.log(previous);
console.log(current);

let upcoming = previous + current;

while(upcoming < 100){
    console.log(upcoming);
    previous = current;
    current = upcoming;

    upcoming = previous + current;
}
