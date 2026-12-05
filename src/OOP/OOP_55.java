  package OOP;

  interface Pistol {

      // Variables are static and final in interfaces
      int bullets = 9;
      String model = "Desert Eagle .357";

      void load();
      void fire();
  }

  class Desert_Eagle implements Pistol {

      public void load() {
          System.out.println("Loading The Pistol....");
      }

      public void fire() {
          System.out.println("Fired....");
      }

  }

  public class OOP_55 {
    public static void main(String[] args) {


       Pistol obj;
       obj = new Desert_Eagle();

        System.out.println("Total Bullets:- " +Pistol.bullets);
        System.out.println("Model:- " + Pistol.model);

        obj.load();
        obj.fire();

    }
}
