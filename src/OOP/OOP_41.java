  package OOP;
  // Object Class and toString() Method Overriding

  class Tablet {

      String brand;
      int price;

      public String toString() {
          return "Brand:- " + brand + " | " + "Price:- " + price;
      }
  }

  public class OOP_41 {
    public static void main(String[] args) {

        Tablet obj = new Tablet();
        obj.brand = "Apple";
        obj.price = 244000;

        System.out.println(obj.toString());
        System.out.println(obj);

    }
}
