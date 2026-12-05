  package OOP;

  enum Bikes {

      Bullet_350(252000), Classic_350(264000), GT_650(372000), Interceptor_650(374000);

     private int price;

     Bikes(int price) { // The constructor of enum is private by default
          this.price = price;
      }

      public int getPrice() {
          return price;
      }

      public void setPrice(int price) {
          this.price = price;
      }
  }

  public class OOP_59 {
      public static void main(String[] args) {

          Bikes bk = Bikes.Classic_350;
          System.out.println("Model:- " +bk + " | " + "Price:- " + bk.getPrice());

          System.out.println("----------------------------------------");

          Bikes [] bik = Bikes.values();

          for (Bikes bks : bik) {
              System.out.println("Model:- " + bks + " | " + "Price:- " + bks.getPrice());
          }

      }
  }
