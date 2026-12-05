  package OOP;

  class Coach {
      private String brand;
      private int price;


      // Constructor Overloading

      Coach() { // Default Constructor
          brand = "Volvo";
          price = 18500000;
      }

      Coach(String brand, int price) { // Parameterized Constructor
          this.brand = brand;
          this.price = price;
      }

      public String getBrand() {
          return brand;
      }

      public int getPrice() {
          return price;
      }
  }

  public class OOP_12 {
    public static void main(String[] args) {

        Coach obj1 = new Coach();
        Coach obj2 = new Coach("Bharat Benz", 18500000);

        System.out.println("Brand:- " + obj1.getBrand() + " | " + obj1.getPrice());
        System.out.println("Brand:- " + obj2.getBrand() + " | " + obj2.getPrice());

    }
}
