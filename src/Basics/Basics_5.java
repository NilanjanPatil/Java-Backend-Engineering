package Basics;

public class Basics_5 {
    public static void main(String[] args) {

        int x = 10;
        int y = 20;
        int z = 16;

        if(x > y && x > z)
            System.out.println(x);
        else if (y > x && y > z)
            System.out.println(y);
        else
            System.out.println(z);



        int i = 50;
        String result = (i % 2 == 0) ? "Even" : "Odd";
        System.out.println(result);




    }
}
