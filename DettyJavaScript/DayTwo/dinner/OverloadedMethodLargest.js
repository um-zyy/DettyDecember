let array = [1,2,34,54,6,33,94,20,23,24,18];
let result =secondLargestCheckers(array);
console.log("The secondLargest number is "+ result);



function secondLargestCheckers(array) {
let largest = 0;
let secondLargest =0;
for(let index = 1; index < array.length; index++) {
    if( array[index] > largest) {
      secondLargest = largest;
      largest = array[index];
      }
      else if (array[index] > secondLargest) {
        secondLargest = array[index];
      }
      }
return secondLargest;
}

function secondLargestChecker( number1,  number2,number3, number4) {
let largest = number1;
let secondLargest =number1;
    if( number2 > largest) {
      secondLargest = largest;
      largest = number2;
      }
    if( number3 > largest) {
      secondLargest = largest;
      largest = number3;
      }      
    if( number4 > largest) {
      secondLargest = largest;
      largest = number3;
      }     
return secondLargest;
}

