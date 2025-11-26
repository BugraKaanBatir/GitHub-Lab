import java.util.Scanner;

public class se115w2 {
    public static void main(String[] args) {
        //TASK 1
        System.out.println("What is your name?");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("How old are you?");
        int age = sc.nextInt();
        System.out.printf("Welcom %s, you will be %02d next year.\n", name, ++age);



        // TASK2
        System.out.println("Enter a float");
        float a1 = sc.nextFloat();
        int a2= (int)a1;
        System.out.println(a2);
        System.out.println("Enter a int");
        int a3 = sc.nextInt();
        float a4 = (float)a3;
        System.out.println(a4);


        //TASK3
        System.out.println("Enter a kuruş");
        int b1 = sc.nextInt();
        int b2 = b1/100;
        int b3 = b1%100;
        System.out.println(b1 + " kuruş = " + b2 +"," + b3 + " liradır" );
        System.out.println("Each(3 people) = " + b1/3 + " take kuruş");
        System.out.println("Each(3 people) = " + b2/3 + "," + b3 + " take lira");
        System.out.println("Remining kuruş = " + b1%3);

        //TASK4
        int x = 5;
        System.out.println(x++);
        System.out.println(++x);
        int w = 3;
        int e = w++ + ++w + w--;
        System.out.println("w = " + w + ", e = " + e);

        //TASK5
        System.out.println("Enter quiz 1 score");
        int q1 = sc.nextInt();
        System.out.println("Enter quiz 2 score");
        int q2 = sc.nextInt();
        System.out.println("Enter quiz 3 score");
        int q3 = sc.nextInt();
        System.out.println("Enter final exam score");
        int f1 = sc.nextInt();
        float qt = (q1+q2+q3)/3;
        float fg = (qt*4/10)+(float)f1*6/10;
        System.out.printf("Your final grade is %.2f\n",fg);

        //TASK6
        System.out.println("Enter a Celsius");
        int ce = sc.nextInt();
        float fa = (float)ce*9/5+32;
        System.out.println(ce + "Celsius =" + fa + "Fahrenheit");






    }
}