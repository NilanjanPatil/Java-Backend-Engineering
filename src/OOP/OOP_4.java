package OOP;

public class OOP_4 {
    public static void main(String[] args) {

        String name1 = "Nilanjan";
        String name2 = "Patil";
        name1 = name1 + "Sanjay";

        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name1 + " " + name2);
        System.out.println(name1.charAt(5));
        System.out.println(name2.toLowerCase());
        System.out.println(name1.toUpperCase());
        System.out.println(name2.compareTo(name1));
        System.out.println(name1.compareTo(name2));
        System.out.println(name1.concat(name2));



        String s1 = "Nilanjan";
        String s2 = "Nilanjan";

        System.out.println(s1 == s2);

        System.out.println("--------------------------------");



        // StringBuffer

        StringBuffer sb1 = new StringBuffer();
        StringBuffer sb2 = new StringBuffer("Nilanjan");

        System.out.println(sb1.capacity());
        System.out.println(sb2.capacity());

        System.out.println(sb1.length());
        System.out.println(sb2.length());

        sb1.append(" Sanjay");
        System.out.println(sb1);

        sb2.append(" Patil");
        System.out.println(sb2);

        String str1 = sb1.toString();
        System.out.println(str1);

        sb1.insert(0, "Patil");
        System.out.println(sb1);

        sb2.insert(14, " The Great");
        System.out.println(sb2);

        sb2.setLength(30);
        System.out.println(sb2);

        sb1.ensureCapacity(100);
        System.out.println(sb1);

        sb1.deleteCharAt(0);
        System.out.println(sb1);

        System.out.println("--------------------------------");



        // StringBuilder

        StringBuilder sd1 = new StringBuilder();
        StringBuilder sd2 = new StringBuilder("Nilanjan");

        System.out.println(sd1.capacity());
        System.out.println(sd2.capacity());

        System.out.println(sd1.length());
        System.out.println(sd2.length());

        sd1.append(" Sanjay");
        System.out.println(sd1);

        sd2.append(" Patil");
        System.out.println(sd2);

        String str2 = sd1.toString();
        System.out.println(str2);

        sd1.insert(0, "Patil");
        System.out.println(sd1);

        sd2.insert(14, " The Great");
        System.out.println(sd2);

        sd2.setLength(30);
        System.out.println(sd2);

        sd1.ensureCapacity(100);
        System.out.println(sd1);

        sd1.deleteCharAt(0);
        System.out.println(sd1);



    }
}
