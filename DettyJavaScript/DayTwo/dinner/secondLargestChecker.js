function secondLargestChecker( array) {
let largest = array[0];
let secondLargest =array[0];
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

function secondLargestChecker (int number1, int number2, int number3, int number4) {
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

}
