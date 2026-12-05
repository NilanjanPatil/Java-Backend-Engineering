package OOP;

public class OOP_70 {
    public static void main(String[] args) {

        String str = null;

        try
        {
            System.out.println(str.length());
        }
        catch (Exception e)
        {
            System.out.println("Something went wrong...!! " +e);
        }
    }
}
