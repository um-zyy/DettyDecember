public class NegeativeArrayCounter{
public static void main(String...args){
int [] array = {2,3,-4,0,-2,9,5,-6,-4,5,-4,-7};
int result = negativeCounter(array);
System.out.println("The number of negative numbers are " + result);
}





public static int negativeCounter ( int [] array) {
int negativeCounter = 0;
for (int index = 0; index < array.length; index++) {
    if ( array[index] < 0 ) {
      negativeCounter++;
      }
}
return negativeCounter;
}


}

