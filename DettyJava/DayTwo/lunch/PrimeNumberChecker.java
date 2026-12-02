import java.util.Scanner;
public class PrimeNumberChecker {
public static void main(String...args) {
Scanner input = new Scanner(System.in);
System.out.println("Enter any random number: ");
int userInput = input.nextInt();
int primeChecker = 0;
//int count = 1;
//int counter = 1 ;

for (int count = 1; count<=userInput; count++) {
  primeChecker = 0;
  for (int counter = 1; counter<= count; counter++) {
    if (count % counter == 0) {
        primeChecker += 1;
        }
        //counter++;
        }
  if (primeChecker == 2) {
  System.out.println(count);
  }
//count++;

}
}
}

