  package OOP;
  // Polymorphism

  class Vehicle {
      public void show() {
          System.out.println("Is Vehicle");
      }

  }

  class Train extends Vehicle {
      public void show() {
          System.out.println("Is Train");
      }

  }

  class Ship extends Vehicle {
      public void show() {
          System.out.println("Is Ship");
      }
  }

  public class OOP_37 {
     public static void main(String[] args) {

        // Runtime Polymorphism - Dynamic Method Dispatch
        Vehicle obj = new Vehicle();
        obj.show();

        obj = new Train();
        obj.show();

        obj = new Ship();
        obj.show();

     }
}

