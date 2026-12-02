import java.util.Scanner;
public class practise {
public static void main(String...args){
Scanner input = new Scanner(System.in);
System.out.println("Welcome to my Number Game. "+"\nDo you wish to play (yes/no): ");
String userChoice = input.nextLine();
userChoice = userChoice.toLowerCase();
int correctGuess = 60;
if (userChoice.equals("yes")) {
  while (userChoice .equals("yes")) {
    System.out.println("Try to guess the correct number(the game wont stop till you guess the right number) ): ");
    int userGuess = input.nextInt();
    if (correctGuess == userGuess) {
      System.out.println("Congratulations you have guessed the correct number.");
      break;
      }
    else {
        int differenceInGuesses = userGuess - correctGuess;
        if (differenceInGuesses > 0 ) {
            System.out.println("Your guess is too high");
            }
        else {
            System.out.println("Your guess is too low");
            }
            }
    }
    }
else {
  System.out.println("Invalid start command");
  }
  System.out.println("Thank you for playing");
}
}
