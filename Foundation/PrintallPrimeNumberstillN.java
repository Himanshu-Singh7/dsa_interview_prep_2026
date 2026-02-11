import java.util.Scanner;

public class PrintallPrimeNumberstillN {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the range");
        int low = scn.nextInt();
        int high = scn.nextInt();

        for(int i = low ; i <= high ; i++){
            int count = 0;
            for(int j = 2 ; j * j <= i ; j++){
                if (i % j == 0) {
                    count++;
                    break;
                }
            }
            if(count == 0){
                System.out.println(i);
            }
        }

    }
}
