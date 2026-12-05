package Basics;

public class Basics_7 {
    public static void main(String[] args) {



        // While loop

        int i = 1;

        while (i <= 5) {
            System.out.println("Hii " + i);
            i++;

        }



        // Nested While Loop

        int n = 1;

        while (n <= 5) {
            System.out.println("Hii " + n);

            int m = 1;

            while (m <= 4) {
                System.out.println("Hello " + m);
                m++;
            }
            n++;
        }



        // Do While Loop

        int x = 1;

        do
        {
            System.out.println("Hii " + x);
            x++;
        }
        while (x <= 4);



        // For Loop

        for (int a=1; a<=7; a++) {
            System.out.println("Day " + a);
        }

        for (int b=5; b>=1; b--) {
            System.out.println("Hello " + b);
        }



        // Nested For Loop

        for (int c=1; c<=5; c++) {
            System.out.println("DAY " + c);

            for (int d=1; d<=9; d++) {
                System.out.println("  " + (d+8) + " - " + (d+9));
            }
        }


    }
}
