public class SumOfFives{
    public static void main(String[] args){

        int total = 0;
        for(int num=1;num<101;num++){
            if(num%5==0){
                total+=num;
            }
        }
        System.out.println("Total of all multiples of 5 between 1 and 100: " + total);
    }
}
