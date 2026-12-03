public class Checker {



public static int secondLargestChecker(int[] array) {
int largest = array[0];
int secondLargest =array[0];
for(int index = 1; index < array.length; index++) {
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

public static int secondLargestChecker(int number1, int number2, int number3, int number4) {
int largest = number1;
int secondLargest =number1;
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
