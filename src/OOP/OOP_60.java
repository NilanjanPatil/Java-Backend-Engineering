  package OOP;

  enum Cars {

      Land_Cruiser(21100000), G_Wagon(17600000), Defender;

      private int price;


      Cars() {
          price = 18400000;
      }

      Cars(int price) {
          this.price = price;
      }

      public int getPrice() {
          return price;
      }

      public void setPrice(int price) {
          this.price = price;
      }
  }

  public class OOP_60 {
      public static void main(String[] args) {

          Cars c = Cars.Land_Cruiser;
          System.out.println(c);

          System.out.println("----------------------------------------");

          System.out.println("Model:- " + c + " | " + "Price:- " + c.getPrice());

          System.out.println("----------------------------------------");

          for (Cars ca : Cars.values()) {
              System.out.println("Model:- " + ca + " | " + "Price:- " + ca.getPrice());
          }

      }
}
