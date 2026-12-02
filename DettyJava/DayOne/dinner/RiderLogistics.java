import java.util.Scanner;
public class RiderLogistics {
public static void main(String...args) {
Scanner input = new Scanner(System.in);
System.out.println("How many packages were you able to deliver: ");
int userInput = input.nextInt();
String result = logisticsCalculator(userInput);
System.out.println(result);
}





public static String logisticsCalculator ( int userInput) {
int basePay = 5000;
int totalPay = 0;
if (userInput < 0 || userInput > 100) {
  System.out.println("Invalid Input");
}
else if (userInput >= 70) {
     totalPay = (userInput * 500) + basePay;
    }
else if (userInput >= 60 && userInput <= 69 ) {
     totalPay = (userInput * 250) + basePay;
    }
else if (userInput >= 50 && userInput <= 59 ) {
     totalPay = (userInput * 200) + basePay;
    }
else if ( userInput < 50 ) {
     totalPay = (userInput * 160) + basePay;
    }
return ("Your total pay for delivering " + userInput + " packages is " + totalPay );
}
}

