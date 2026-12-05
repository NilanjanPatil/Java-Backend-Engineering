  package OOP;

  class Royal_Enfield {

      String model;

      public void show() {
          System.out.println("Showing...");
      }

      static class Bullet { // Static nested class

          int price;

          public void ride() {
              System.out.println("Riding");
          }
      }
  }

  public class OOP_50 {
    public static void main(String[] args) {

        Royal_Enfield obj1 = new Royal_Enfield();

        obj1.model = "Supernova";
        System.out.println(obj1.model);

        obj1.show();


        Royal_Enfield.Bullet obj2 = new Royal_Enfield.Bullet();

        obj2.price = 262000;
        System.out.println(obj2.price);

        obj2.ride();

    }
}
