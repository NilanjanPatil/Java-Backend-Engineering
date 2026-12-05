  package OOP;

  class C {
      public C() {
          System.out.println("Object Created");
      }

      public void show() {
          System.out.println("Show");
      }
  }

  public class OOP_24 {
      public static void main(String[] args) {

         C obj = new C();
         obj.show();

      }
  }
