import java.util.Arrays;
public class ArrayReversal{
    public static int[] flipArray(int[] array){

        for(int index = 0;index<array.length/2;index++){
            int temp = array[index];

            array[index] = array[array.length-1-index];
            array[array.length-1-index] = temp;
        }
        return array;
    }

    public static void main(String[] args){
        int[] array = {15,80,3,420,66};

        int[] flipped = flipArray(array);
        System.out.println("Flipped array: " + Arrays.toString(flipped));
    }
}
