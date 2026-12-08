import java.util.Scanner;
import java.util.Arrays;

public class FiveLetterWords{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Type any sentence: ");
        String userSentence = input.nextLine();

        char[] letters = new char[userSentence.length()];

        for(int index=0;index<letters.length;index++){
            letters[index] = userSentence.charAt(index);
        }
        System.out.println("The characters in the sentence are: " + Arrays.toString(letters));

        int longWordCount = 0;
        int wordLength = 0;
        for(int index=  0;index < letters.length; index++){
            if(letters[index] != ' '){
                wordLength++;
            }
            else{
                if(wordLength >=5  ){
                    longWordCount++;
                }
                  wordLength = 0;
                }
              if (index == letters.length-1 && wordLength >=5 ) {              
                    longWordCount++;
              }
            
            }
        
        System.out.println("Number of words with 5 or more letters: " + longWordCount);
    }
}
