import java.util.Scanner;

public class CourseQuizGrader {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter the number of students: ");
int numberStudents = input.nextInt();
System.out.print("Enter the number of quizzes: ");
int numberQuizzes = input.nextInt();
int [][] numbers = new int[numberStudents][numberQuizzes];
int student = 1;
int quizzes = 1;
for (int row = 0; row < numbers.length; row++) {
    System.out.println("-----Student"+ student +"-----");
for (int column = 0; column < numbers[row].length; column++) {
    System.out.print("Score for Quiz "+ quizzes +" : ");
    numbers[row][column] = input.nextInt();
    quizzes += 1;
    }
    student += 1;
    quizzes = 1;
    }
System.out.println("========== QUIZ GRADE REPORT ==========");

for (int column = 0; column <= numbers[0].length; column++) {
if (column == 0) {
System.out.print("STUDENT\t");
}
else {
System.out.print("\tQZ"+column);
}
}
System.out.print("\tAVG");
int results = 0;
for (int row = 0; row < numbers.length; row++) {
    System.out.print("\nStudent " + (row +1)+ "\t");
for (int column = 0; column < numbers[row].length; column++) {
   System.out.print(numbers[row][column] + "\t");
   results += numbers[row][column];
   }
System.out.print((results/numberQuizzes) + "\t");
results = 0;
   }
   
System.out.print("\n=======================================");
int sum = 0;
int largest = 0;
int count =0;
for (int column = 0; column < numberQuizzes; column++) {
if (column == 0){
System.out.print("\nQuiz averages:");
}
for (int row = 0; row < numbers.length; row++) {
sum += numbers[row][column]; 
}
int average = (sum/numberStudents);
if (average > largest) {
largest = average;
count = column;
}
System.out.print("   QZ" + (column+1) + ": " + average);
average = 0;
}
System.out.print("\n");
System.out.println("Best quiz: Quiz" + (count+1) + " (" + largest +")") ;
}
}
