package OOP;

class NilanjanException extends Exception {

    public NilanjanException(String string) {
        super(string);
    }
}

public class OOP_72 {
    public static void main(String[] args) {

        int i = 20;
        int j = 0;

        try {
            j = 18/i;
            if (j==0)
                throw new NilanjanException("I don't want to print zero");
        }
        catch (NilanjanException n)
        {
            j = 18/1;
            System.out.println("That's the default output " + n);
        }
        System.out.println(j);
    }
}
