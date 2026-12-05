  package OOP;

  class Motorcycle {

      String brand;

      public void show() {
          System.out.println("Showing...");
      }

      class Classic_350 { // Inner class/Non-Static nested class

          public void ride() {
              System.out.println("Riding...");
          }
      }
  }

  public class OOP_49 {
    public static void main(String[] args) {

        Motorcycle obj1 = new Motorcycle();
        obj1.show();

        Motorcycle.Classic_350 obj2 = obj1.new Classic_350();
        obj2.ride();


        obj1.brand = "Royal Enfield";

        System.out.println(obj1.brand);

    }
  }
