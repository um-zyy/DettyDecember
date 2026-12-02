import java.util.Scanner;
public class LoveChecker {
public static void main(String...args) {
Scanner input = new Scanner(System.in);
System.out.println("Enter the number of petals that he got: ");
int firstUserInput = input.nextInt();
System.out.println("Enter the number of petals that she got: ");
int secondUserInput = input.nextInt();

boolean loveResult = loveChecker(firstUserInput,secondUserInput);

if (loveResult == true) {
System.out.println("The both of you are in love");
}
else{
System.out.println("Sadly the both of you are NOT in love");
}
}







public static boolean loveChecker( int first, int second) {
int firstResult = 0;
int secondResult = 0;
if (first % 2 == 0) {
firstResult = 1;
}
if (second % 2 == 0) {
secondResult = 1;
}
 if ( firstResult == secondResult ) {
 
 return false;
 }
 else {
 return true;
 }
 }
 }

