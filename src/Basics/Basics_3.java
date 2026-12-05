package Basics;

public class Basics_3 {
    public static void main(String[] args) {



        // Arithmetic Operators

        int num1 =  18;
        int num2 =  30;
        int num3 = 31;
        int num4 = 31;
        int num5 = 15;

        System.out.println(num1 + num2 + num3 + num4 + num5);
        System.out.println(num2 - num1 );
        System.out.println(num1 * num2);
        System.out.println(num2 / num1);
        System.out.println(num1 % num2);



        // Unary Operator

        int i = 40;
        i++;
        System.out.println(i);

        int j = 50;
        j--;
        System.out.println(j);

        int k = 60;
        ++k;
        System.out.println(k);

        int f = 70;
        --f;
        System.out.println(f);



        // Assignment Operator

        int n = 60;
        n += 2;
        System.out.println(n);

        int o = 70;
        o -= 2;
        System.out.println(o);

        int z = 80;
        z *= 2;
        System.out.println(z);

        int m = 90;
        m /= 3;
        System.out.println(m);



        // Relational Operators

        int a = 10;
        int b = 20;
        boolean r = a > b;
        System.out.println(r);

        int c = 15;
        int d = 20;
        boolean e = c < d;
        System.out.println(e);

        int p = 25;
        int q = 30;
        boolean s = p == q;
        System.out.println(s);

        int x = 35;
        int y = 40;
        boolean u = x != y;
        System.out.println(u);

        int v = 45;
        int w = 50;
        boolean l = v <= w;
        System.out.println(l);

        int g = 55;
        int h = 60;
        boolean t = g >= h;
        System.out.println(t);



        // Logical Operators

        int A = 5;
        int B = 7;
        int C = 12;
        int D = 20;

        boolean R = A < B && D > C;
        System.out.println(R);

        boolean E = C < D && A > B;
        System.out.println(E);

        boolean S = A < B || B > C;
        System.out.println(S);

        boolean U = D < C || B > A;
        System.out.println(U);

        boolean L = A > B;
        System.out.println(!L);

        boolean T = A < B;
        System.out.println(!T);



        // Ternary Operator

        int age = 20;
        String rslt = (age >= 18) ? "Adult" : "Minor";
        System.out.println(rslt);


        // Bitwise Operator

        int X = 10;
        int Y = 20;

        System.out.println(X & Y);
        System.out.println(X | Y);
        System.out.println(X ^ Y );
        System.out.println(~ X);
        System.out.println(~ Y);
        System.out.println(X << 1);
        System.out.println(X << 2);
        System.out.println(Y << 1);
        System.out.println(Y << 2);
        System.out.println(X >> 1);
        System.out.println(X >> 2);
        System.out.println(Y >> 1);
        System.out.println(Y >> 2);



        // instanceof operator

        String name = "Nilanjan";
        System.out.println(name instanceof String);
        System.out.println(name instanceof Object);




    }
}
