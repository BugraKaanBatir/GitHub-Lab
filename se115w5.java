import java.util.Scanner;

public class se115w5 {


    static long fac(int n) {
        if (n == 0) return 1L;
        return n * fac(n - 1);
    }


    static int sumDigits(int n) {
        n = Math.abs(n);
        if (n < 10) return n;
        return (n % 10) + sumDigits(n / 10);
    }


    static long pow(long base, int exp) {
        if (exp == 0) return 1L;
        return base * pow(base, exp - 1);
    }


    static long fib(int n) {
        if (n == 0) return 0L;
        if (n == 1) return 1L;
        return fib(n - 1) + fib(n - 2);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TASK 0
        System.out.println("Enter a number");
        int n = sc.nextInt();
        System.out.println("factorial(" + n + ") = " + fac(n));

        // TASK 1
        System.out.println("Enter a number");
        int n1 = sc.nextInt();
        System.out.println("sumDigits(" + n1 + ") = " + sumDigits(n1));


        //TASK 2
        System.out.println("Enter a base number");
        int n2 = sc.nextInt();
        System.out.println("Enter a exp number");
        int n3 = sc.nextInt();
        System.out.println("power(" + n2 + "," + n3 + ") = " + pow(n2, n3));


        // BONUS
        System.out.println("Enter a number");
        int n4 = sc.nextInt();
        System.out.println("fib(" + n4 + ") = " + fib(n4));

    }
}
