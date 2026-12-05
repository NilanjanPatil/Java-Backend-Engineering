  package OOP;

  class B {

      public B() {
          System.out.println("Object Created");
      }

      public void show() {
          System.out.println("Show");
      }
  }

  public class OOP_23 {
      public static void main(String[] args) {
          B obj; // Reference Creation
          obj = new B();

          obj.show();
      }
  }
