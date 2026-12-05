  package OOP;

  abstract class Smartphone {

      public abstract void call();
      public abstract void fold();

      public void playGame() {
          System.out.println("Playing Game...");
      }
  }

  abstract class Samsung_Galaxy extends Smartphone {

     public void call() {
         System.out.println("Calling...");
     }
 }

  class Updated_Samsung_Galaxy extends Samsung_Galaxy { // Concrete class
      public void fold() {
          System.out.println("Folding...");
      }
  }


  public class OOP_48 {
    public static void main(String[] args) {

        Smartphone obj = new Updated_Samsung_Galaxy();

        obj.call(); obj.playGame(); obj.fold();
    }
}
