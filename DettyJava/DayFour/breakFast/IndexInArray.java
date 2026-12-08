import java.util.Scanner;
import java.util.Arrays;

public class IndexInArray{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        String[] friends = {"Emeka","Victor","Daniel","Chisom","Favour","Atuns"};
        System.out.println("Available names: " + Arrays.toString(friends));

        System.out.println("Type any one of the names above: ");
        String searchName = input.nextLine();

        
        for(int position=0;position<friends.length;position++){
            if(friends[position].equals(searchName)){
                System.out.println("Found it at position " + position);
                break;
            }
        }
        if(position == friends.length){
            System.out.println("Name not in the list, result: -1");
        }
    }
}
