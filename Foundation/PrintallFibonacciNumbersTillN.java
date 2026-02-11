import java.util.Scanner;

public class PrintallFibonacciNumbersTillN {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number till which you want to print Fibonacci numbers:");
        int n = scn.nextInt();
        int a = 0;
        int b = 1;
        for(int i = 0 ; i <= n ; i++){
            System.out.println(a);
            int c = a + b;
            a = b;
            b = c;
        }
    }
}
//SubTask- print all prime fibonacci till N;
class PrintAllPrimeFibonacciTillN {
    public static boolean isPrime(int n) {
        if (n < 2) {        // 0 and 1 are not prime
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter limit: ");
        int n = scn.nextInt();
        int a = 0;
        int b = 1;
        System.out.println("Prime Fibonacci numbers till " + n + ":");
        while (a <= n) {
            if (isPrime(a)) {
                System.out.println(a);
            }
            int c = a + b;
            a = b;
            b = c;
        }
        scn.close();
    }
}
