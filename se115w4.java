import java.util.Scanner;

public class se115w4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TASK1

        System.out.println("Enter a number");
        int a = sc.nextInt();

        for (int i = 1; i <= a; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }


        // TASK2

        System.out.println("Start");
        int b1 = sc.nextInt();
        System.out.println("Finish");
        int b2 = sc.nextInt();
        int s1 = 0;
        for (int i = b1; i <= b2; i++) {
            s1 += i;
        }
        System.out.println(s1);


        // TASK3

        System.out.println("Enter a number");
        int f = sc.nextInt();
        int s2 = 1;

        for (int i = 1; i <= f; i++) {
            s2 *= i;
        }
        System.out.println(s2);


        // TASK4

        System.out.println("enter a number");
        int g1 = sc.nextInt();
        int toplam = 0;
        while (g1 != 0) {
            int kalan = g1 % 10;
            toplam = toplam * 10 + kalan;
            g1 /= 10;

        }
        System.out.println(toplam);

        // TASK5

        System.out.println("Enter a number");

        int g5 = sc.nextInt();

        for (int i = 1; i <= g5; i++) {
            boolean d = false;

            if (i % 3 == 0) {
                System.out.print("Fizz");
                d = true;
            }

            if (i % 5 == 0) {
                System.out.print("Buzz");
                d = true;
            }

            if (!d) {
                System.out.print(i);
            }

            System.out.println();

        }

        // TASK6

        System.out.println("start");
        int s = sc.nextInt();

        System.out.println("end");
        int end = sc.nextInt();

        int adim = 0;

        while (s != end && adim < 1000) {
            System.out.print("Step " + adim + " → " + s +"    ");
            if (s % 2 == 0) {
                System.out.println("even → n / 2");
                s /= 2;
            } else if (s % 3 == 0) {
                System.out.println("divisible by 3 → n + 4");
                s += 4;
            } else if (isPrime(s)) {
                System.out.println("prime → n * 2");
                s *= 2;
            } else {
                System.out.println("none → n + 1");
                s += 1;
            }
            adim++;

        }
        if (s == end) {
            System.out.println("Step" + adim + "end");
        } else {
            System.out.println("Infinite loop detected");
        }
    }


    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}

