import java.util.Random;
import java.util.Scanner;

public class se115w3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random randomGenerator = new Random();


        //TASK1
        System.out.println("Scenario 1");
        int h = randomGenerator.nextInt(24);
        int m = randomGenerator.nextInt(60);
        System.out.println(h + ":" + m);
        if (h>m) {
            System.out.println(h + ">" + m);
        } else if (h<m) {
            System.out.println(h + "<" + m);
        } else {
            System.out.println(h + "=" + m);
        }


        //TASK2
        System.out.println("Scenario 2");
        System.out.println("Enter your id number");
        long id = sc.nextLong();

        if (id%2 == 0 && id%3 != 0) {
            System.out.println("Your team is ALPHA");
        } else if (id%5 == 0 || id%7 == 0) {
            System.out.println("Your team is BETA");
        } else if (id%9 > 5) {
            System.out.println("Your team is  THETA");
        } else {
            System.out.println("Your team is  SIGMA");
        }


        //TASK3
        System.out.println("Scenario 3");
        int n1 = randomGenerator.nextInt(1000);
        int n2 = randomGenerator.nextInt(1000);
        System.out.println("First number is " + n1);
        System.out.println("Second number is " + n2);
        System.out.println("Select the operation(1 = +,2 = -,3 = *,4 = /)");

        int islem = sc.nextInt();
        double sonuc;
        switch(islem) {
            case 1:
                System.out.println(n1 + n2);
                break;
            case 2:
                System.out.println(n1 - n2);
                break;
            case 3:
                System.out.println(n1 * n2);
                break;
            case 4:
                if (n2 == 0) {
                    System.out.println("Second number cant to be 0");
                } else {
                    System.out.println(n1/n2 + "(quotient as an integer)");
                    System.out.println((float)n1/(float)n2 + "(quotient as a decimal number)");
                }
                break;
            default:
                System.out.println("Invalid input");
                break;
        }


        //TASK4
        System.out.println("Scenario 4");
        System.out.println("Enter 3 integer side lengths(1-500)");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a<=0 || b<=0 || c<=0) {
            System.out.println("“INVALID LENGTH");
        } else if (a + b > c && a + c > b && b + c > a){
            if (a==b && b==c) {
                System.out.println("This triangle is EQUILATERAL" + "and perimeter is " + (a+b+c));
            } else if ((a==b && b!=c) || (a==c && b!=c) || (c==b && b!=a)) {
                System.out.println("This triangle is ISOSCELES" + " and perimeter is " + (a+b+c));
            } else if (a!=b && b!=c && a!=c) {
                System.out.println("This triangle is SCALENE" + " and perimeter is " + (a+b+c));
            } else {
                System.out.println("This is NOT A TRIANGLE");
            }





            }
        }





    }
