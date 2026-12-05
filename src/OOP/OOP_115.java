package OOP;
// record class

record Businessman (String name, int income) { }

public class OOP_115 {
    public static void main(String[] args) {

        Businessman b1 = new Businessman("Nilanjan", 50000000);
        Businessman b2 = new Businessman("Aryan", 50000000);

        System.out.println(b1.equals(b2));
        System.out.println(b1);
        System.out.println(b2);

    }
}
