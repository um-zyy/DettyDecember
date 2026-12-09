import java.util.Scanner;
import java.util.Arrays;
public class CardNumberChecker {
public static void main(String...args){
Scanner input = new Scanner(System.in);
System.out.println("Enter your credit card number to generate it's details: ");
long userCardNumber = input.nextLong();
String userCard = userCardNumber + "";
if (inputValidator(userCard) == true) {
  System.out.println(CardType(userCard));
  }
System.out.println("Credit Card Number: " + CardNumber(userCard));
System.out.println("Credit Card Digit Length: " + CardLength(userCard));
System.out.println("Credit Card Validity Status: " + ValidityChecker(userCardNumber,userCard));
}




public static boolean inputValidator ( String userCard ){
if ( userCard.length() > 1) 
  return true;
else
  return false;
}


public static String CardType( String userCard) {
if (userCard.length() > 2) {
char typeOfCard = userCard.charAt(0);
char typeOfCard2 = userCard.charAt(1);

switch (typeOfCard) {
    case '4' -> { 
        return "Credit Card Type: Visa Card";
        }
    case '5' -> {
        return "Credit Card Type: MasterCard";
        }
    case '3' -> {
        if ( typeOfCard2 == '7') {
          return "Credit Card Type: American Express Card ";
          }
        else {
          return "Credit Card Type: Invalid Card Type";
          }
          }
    case '6' -> {
          return "Credit Card Type: Discover Card" ;
          }
    default -> {
          return "Credit Card Type: Invalid Card Type" ;
          }
          }
          }
  else {
  return "Credit Card Type: Invalid Card Type" ;
  }
}
      
      
      
      
public static String CardNumber (String userCard) {
return userCard;
}

public static int CardLength ( String userCard) {
int userCardLength = userCard.length();
return userCardLength ;
 }
 
 
 
 
public static String ValidityChecker ( long userCardNumber, String userCard ) {
int firstTest = 0;
int secondTest = 0;
int [] userCardArray = new int [userCard.length()];
int cardArrayIndex = (userCard.length()-1);
while (userCardNumber > 0 ) {
    userCardArray[cardArrayIndex] = (int)(userCardNumber % 10);
    userCardNumber = (long)( Math.floor(userCardNumber / 10));
    cardArrayIndex -= 1;
    }

for (cardArrayIndex = 1; cardArrayIndex == userCardArray.length; cardArrayIndex += 2) {
 int doubleCardDIgit = userCardArray[cardArrayIndex] * 2;
  if (doubleCardDIgit < 10){
    firstTest += doubleCardDIgit;
    }
  else {
    firstTest += (doubleCardDIgit % 10);
    firstTest += (Math.floor(doubleCardDIgit/10));
    } 
}

for (cardArrayIndex = 0; cardArrayIndex < userCardArray.length; cardArrayIndex += 2) {
  secondTest += userCardArray[cardArrayIndex] * 2;
}

int userCardValidation = firstTest + secondTest ;


if (userCardValidation % 10 == 0) {
 return "Valid";
    }
else {
 return "Invalid";
    }
}
}
