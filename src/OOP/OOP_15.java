  package OOP;

  class Bike
  {
    String model;
   static int cc; // static variable
    int price;

    public void show()
    {
        System.out.println("Model:- " + model + " | " + "CC:- " + cc + " | " + "Price:- " + price);
    }
  }

  public class OOP_15 {
    public static void main(String[] args) {

        Bike obj1 = new Bike();

        obj1.model = "Honda Unicorn";
        Bike.cc = 150; // effect of static keyword
        obj1.price = 200000;


        Bike obj2 = new Bike();

        obj2.model = "Honda Activa";
        Bike.cc = 125; // Effect of static keyword
        obj2.price = 100000;

        Bike.cc = 250; // Effect of static keyword

        obj1.show();
        obj2.show();
    }
}
