import java.util.Scanner;
public class practise {
public static void main(String...args) {
Scanner input = new Scanner(System.in);
int currentBalance = 1000;

String userExit = "exit";

while (userExit.equals("exit")) {
System.out.print("""
                  \n********** Welcome to First Bank Of Nigeria **********
                  The following are the list of functions available for you to perform
                  1. Check Balance.
                  2. Withdraw Balance.
                  3. Deposit
                  4. Exit.
              Enter the corresponding number option to access it:  """);
int userChoice = input.nextInt();

switch (userChoice ) {

              case 1 -> {
System.out.print("""
                  ********** Welcome to Check Balance **********
                  Your avaliable balance is:  \n""" + currentBalance );
                  continue;
                  }
              case 2 -> {
System.out.print("""
                  \n********** Welcome to Withdraw Balance **********
                  How much do you wish to withdraw:   \n""");
                  int userWithdrawal = input.nextInt();
                  currentBalance -= userWithdrawal;
                  if (currentBalance >= 0) {
                      System.out.print("\nCongratulations on a successful withdrawal\n");
                      continue;
                  }
                  else {
                      System.out.print("""
                      \nUnable to complete withdrawal action(Insufficient balance)\n""");
                     currentBalance += userWithdrawal;
                     }
                      
                  continue;
                  }
              case 3 -> {
System.out.print("""
                  \n********** Welcome to Deposit **********
                  How much do you wish to Deposit:   \n""");
                  int userDeposit = input.nextInt();
                  currentBalance += userDeposit;
System.out.print("\nCongratulations on a successful withdrawal\n");
                      continue;
                      }
                }
if (userChoice == 4) {
break;
}
else if (userChoice > 4 || userChoice < 0) {
              System.out.println("\ninvalid input");
                break;
                }
                }
System.out.print("\nThank you for using us"); 
}
}
