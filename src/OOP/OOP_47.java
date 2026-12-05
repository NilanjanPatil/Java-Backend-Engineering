  package OOP;
  // Abstract Class And Abstract Method

  abstract class Television {

      public abstract void start();
      public void playMovie() {
          System.out.println("Playing Movie...");
      }
  }

  class Sony_Bravia extends Television {
      public void start() {
          System.out.println("Starting...");
      }
  }

  public class OOP_47 {
    public static void main(String[] args) {

        Television obj = new Sony_Bravia();
        obj.start();
        obj.playMovie();

    }
}
