package OOP;
class CNFE_1 {
    public void show() {
       try {
           Class.forName("OOP.OOP_72");
           System.out.println("Class Found");
       }
       catch (ClassNotFoundException e) {
           System.out.println("Not able to find the class " + e);
       }
    }
}

public class OOP_73 {

    public static void main(String[] args) {

        CNFE_1 obj = new CNFE_1();
        obj.show();

    }
}
