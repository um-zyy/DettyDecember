import java.util.Arrays;
import java.util.Scanner;

public class StringSplitter{
    public static String[] splitSentence(String sentence){

        char[] chars = new char[sentence.length()];

        int spaceCount = 0;
        for(int spot=0;spot<chars.length;spot++){
            chars[spot] = sentence.charAt(spot);
            if(sentence.charAt(spot) == ' '){
                spaceCount++;
            }
        }

        String[] characters = new String[spaceCount+1];

        int pointer = 0;
        for(int spot=0;spot<characters.length;spot++){
            String character = "";
            for(int step = pointer;step<chars.length;step++){
                if(chars[pointer] != ' '){
                    character += chars[pointer];
                    pointer++;
                }
                else{
                    pointer++;
                    break;
                }
            }
            characters[spot] = character;
        }
        return characters;
    }

    public static void main(String[] args){
        Scanner reader = new Scanner(System.in);

        System.out.println("Type a sentence: ");
        String sentence = reader.nextLine();

        String[] words = splitSentence(sentence);

        System.out.println("Separated words: " + Arrays.toString(words));
    }
}
