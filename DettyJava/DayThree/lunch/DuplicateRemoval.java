import java.util.Arrays;
public class DuplicateRemoval{

    public static int[] removeRepeats(int[] numbers){

        int[] seen = new int[numbers.length];
 System.out.println(numbers.length);
        int count0 = 1;
        int counter = 0;
        for(int outer=0;outer<numbers.length;outer++){
            for(int inner = 0;inner<numbers.length;inner++){
                if (count0 == 1 && numbers[outer] == 0) {
                    seen[counter] = numbers[outer];
                    counter++;
                    count0 += 1;
                    }
            if(seen[inner] == numbers[outer]){
                    break;
                }
                if(inner == seen.length-1){
                    seen[counter] = numbers[outer];
                    counter++;
                }
            }
        }
       
        int[] cleanList = new int[counter];


        for(int spot=0;spot<cleanList.length;spot++){
            cleanList[spot] = seen[spot];
        }
        return cleanList;
    }

    public static void main(String[] args){
        int[] sample = {5,7,7,2,5,9,9,2,4,4,0,0,0};

        int[] answer = removeRepeats(sample);

        System.out.println("List without repeats: " + Arrays.toString(answer));
    }
}
