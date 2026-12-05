  package OOP;

  // Encapsulation
  class Bus
  {
      private String category;
      private int price;

      public Bus() // Default Constructor
      {
         category = "Double-Deck";
          price = 20000000;
      }

      public String getCategory() {
          return category;
      }

      public int getPrice() {
          return price;
      }

  }
  public class OOP_10 {
    public static void main(String[] args) {

        Bus obj = new Bus();

        System.out.println("Category:- " + obj.getCategory() + " | " + "Price:- " + obj.getPrice());

    }
}
