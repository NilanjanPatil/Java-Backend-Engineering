  package OOP;

  class Desktop {
      String brand;
      int price;
     static String name;

      static {
          name = "Desktop";
          System.out.println("In Static Block");
      }

      public Desktop() {
          brand = "";
          price = 45000;
          System.out.println("In Constructor");
      }

      public void show() {
          System.out.println("Brand:- " + brand + " | " + "Price:- " + price + " | " + "Name:- " + name);
      }
  }

  public class OOP_18 {
    public static void main(String[] args) throws ClassNotFoundException {

        Class.forName("OOP.Desktop");

    }
}
