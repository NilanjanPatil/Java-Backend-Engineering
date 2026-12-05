  package OOP;
  // Typecasting -  Up casting & Down casting

  class U {
      public void show1() {
          System.out.println("Show 1");
      }
  }

  class V extends U {
      public void show2() {
          System.out.println("Show 2");
      }
  }

  public class OOP_45 {
    public static void main(String[] args) {

        U obj1 = (U) new V(); // Up Casting
        obj1.show1();

        V obj2 = (V) obj1;  // Down Casting
        obj2.show2();

    }
}
