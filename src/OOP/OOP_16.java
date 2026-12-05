  package OOP;

  class Camera {

      String brand;
      int price;
      static String name;

      public Camera() { // default constructor
          brand = "";
          price = 94000;
          System.out.println("In Constructor");
      }

      static { // static block
          name = "Camera";
          System.out.println("In Static Block");
      }

      public void show() {
          System.out.println("Brand:- " + brand + " | " + "Price:- " + price + " | " + "Name:- " + name);
      }
  }

  public class OOP_16 {
      public static void main(String[] args) {

          Camera obj1 = new Camera();
          obj1.brand = "Sony";
          obj1.price = 94000;

          Camera obj2 = new Camera();
          obj2.brand = "Nikon";
          obj2.price = 93000;

          obj1.show();
          obj2.show();


      }
  }
