public class Fibonacci{
    public static void main(String[] args){

        int previous = 0;
        int current = 1;

        System.out.println("Fibonacci numbers below 100:");
        System.out.printf("%d%n%d%n", previous, current);

        int upcoming = previous + current;

        while(upcoming<100){
            System.out.println(upcoming);
            previous = current;
            current = upcoming;

            upcoming = previous + current;
        }
    }
}
