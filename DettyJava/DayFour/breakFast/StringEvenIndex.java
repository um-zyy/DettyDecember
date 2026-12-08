import java.util.Scanner;
import java.util.Arrays;

public class StringEvenIndex{
    public static void main(String[] args){

        Scanner reader = new Scanner(System.in);

        System.out.println("Type a word or sentence: ");
        String text = reader.nextLine();

        int arraySize = 0;
        if(text.length()%2 == 0){
            arraySize = text.length()/2;
        }
        else{
            arraySize = text.length()/2 + 1;
        }

        char[] evenChars = new char[arraySize];

        int filled = 0;
        for(int spot=0;spot<text.length();spot++){
            if(spot%2==0){
                evenChars[filled] = text.charAt(spot);
                filled++;
            }
        }

        System.out.println("Characters at even positions: " + Arrays.toString(evenChars));
    }
}
