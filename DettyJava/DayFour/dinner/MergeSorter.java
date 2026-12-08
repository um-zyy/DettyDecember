import java.util.Arrays;
public class MergeSorter{

    public static int[] arrangeArray(int[] values){

        for(int passNumber=0;passNumber<values.length-1;passNumber++){
            for(int index=0;index<values.length-1-passNumber;index++){
                if (values[index] > values[index + 1]){

                    values[index] = values[index] + values[index + 1];
                    values[index + 1] = values[index] - values[index + 1];
                    values[index] = values[index] - values[index + 1];

                }
            }
        }
        return values;
    }

    public static int[] joinArrays(int[] listOne, int[] listTwo){
        int[] joinedList = new int[listOne.length + listTwo.length];

        for(int index=0;index<listOne.length;index++){
            joinedList[index] = listOne[index];
        }

        int listTwoindex = 0;
        for(int joinedindex=listOne.length;joinedindex<joinedList.length;joinedindex++){
            joinedList[joinedindex] = listTwo[listTwoindex];
            listTwoindex++;
        }
        return joinedList;
    }

    public static int[] sortAndMerge(int[] firstArray, int[] secondArray){
        int[] first = arrangeArray(firstArray);
        int[] second = arrangeArray(secondArray);

        int[] bothLists = joinArrays(first, second);
        bothLists = arrangeArray(bothLists);
        return bothLists;
    }

    public static void main(String[] args){
        int[] firstArray = {9,2,7,4,1};
        int[] secondArray = {10,3,8,5,6};

        int[] finalArray = sortAndMerge(firstArray, secondArray);

        System.out.println("Merged and sorted list: " + Arrays.toString(finalArray));
    }
}
