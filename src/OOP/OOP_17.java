  package OOP;

  class Laptop {

    String brand;
    int price;
    static String name;

     static  // static block
    {
        name = "Laptop";
        System.out.println("In Static Block");
    }

    public Laptop() // default constructor
    {
        brand = "";
        price = 85000;
        System.out.println("In Constructor");
    }

    public void show()
    {
        System.out.println("Brand:- " + brand + " | " + "Price:- " + price + " | " + "Name:- " + name);
    }
  }

  public class OOP_17 {
      public static void main(String[] args) {

          Laptop obj1 = new Laptop();
          obj1.brand = "Apple";
          obj1.price = 95000;
         // obj1.name = "Laptop";

          Laptop obj2 = new Laptop();
          obj2.brand = "HP";
          obj2.price = 87000;

          obj1.show();
          obj2.show();
      }
  }
