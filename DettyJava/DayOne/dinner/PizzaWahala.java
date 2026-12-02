import java.util.Scanner;
public class practise{
public static void main (String [] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the number of guests available: ");
int userInput = input.nextInt();
int sapaSize = 4;
int smallSize = 6;
int bigBoys = 8;
int odogwu = 12;

int numberOfBoxes=0;
int slicesRemaining=0;
int price=0;
			System.out.print ("""
                          --Enter Type of Pizza--
                         1. Sapa Size
                         2. Small Money
                         3. Big Boys
                         4. Odogwu
      
                        Which type would you prefer: """);
			int choice = input.nextInt();
			
switch (choice){
				case 1 ->{
					if (userInput % sapaSize == 0) {
					numberOfBoxes = userInput / sapaSize;
					}
					
					else{
						numberOfBoxes = (userInput / sapaSize) + 1;
					}
					slicesRemaining = (numberOfBoxes * sapaSize) - userInput ;
					
					price = numberOfBoxes * 2500;
				
				}
				
				case 2 -> {
					if (userInput % smallSize == 0){
					numberOfBoxes = userInput / smallSize;
					}
					else{
						numberOfBoxes = (userInput / smallSize) + 1;
					}
					slicesRemaining = (numberOfBoxes * smallSize) - userInput ;
					
					price = numberOfBoxes * 2900;
					
				}
			case 3 ->{
					if (userInput % bigBoys == 0){
					numberOfBoxes = userInput / bigBoys;
					}
					else{
						numberOfBoxes = (userInput / bigBoys) + 1;
					}
					slicesRemaining = (numberOfBoxes * bigBoys) - userInput ;
					
					price = numberOfBoxes * 4000;
			
				}
				case 4 ->{
					if (userInput % odogwu == 0) {
					numberOfBoxes = userInput / odogwu;
					}
					else{
						numberOfBoxes = (userInput/odogwu) + 1;
					}
					
					slicesRemaining = (numberOfBoxes * odogwu) - userInput ;
					
					price = numberOfBoxes * 5200;
				  }
				default->{
				  System.out.println("Invalid input");
				}

			}
			System.out.println("The Amount of boxes of pizza that should be bought is " + numberOfBoxes);
			System.out.println("The remaining slice would be " + slicesRemaining ); 
			System.out.println("The total price is  "+ price);
		}
	}
