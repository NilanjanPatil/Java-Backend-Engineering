  package OOP;

  class Mobile
  {
      String brand;
      String name;
      int price;

      public void show()
      {
          System.out.println("Brand:- " + brand + " | " + "Name:- " + name + " | " + "Price:- " + price);
      }
  }

  public class OOP_13 {
    public static void main(String[] args) {

        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.name = "SmartPhone";
        obj1.price = 200000;

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.name = "SmartPhone";
        obj2.price = 150000;

        obj1.show();
        obj2.show();
    }
}
