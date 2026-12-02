import java.util.Scanner;
public class practise {
public static void main(String...args) {

Scanner input = new Scanner(System.in);
int userChoice = 0;
String result = "";
while (userChoice != 22) {
  System.out.println("Enter any digits between 1 and 15: ");
  int userInput = input.nextInt();
  if (userInput >= 1 && userInput <= 15) {
    for(int count = 1; count <= userInput; count++){
      result += "*";
    }
    result += "\n";
    }
  else {
  System.out.println("Invalid input." +"\nTry again!");
  continue;
  }
  System.out.println("Do you wish to try again (press only 22 to end) : ");
    userChoice = input.nextInt();
  }
  System.out.println(result);
  }
}
