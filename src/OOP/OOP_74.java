package OOP;
// throws keyword



class CNFE_2 {
    public void show() throws ClassNotFoundException
    {
        Class.forName("OOP_73");

    }
}

public class OOP_74 {
    static {
        System.out.println("Class Found");
    }
    public static void main(String[] args) {

        CNFE_2 obj = new CNFE_2();
        try {
            obj.show();
        }
        catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

    }
}
