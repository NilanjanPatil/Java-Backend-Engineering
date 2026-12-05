  package OOP;
  class P {
      public P () {
         super();
          System.out.println("In P");
      }
      public P (int n) {
          super();
          System.out.println("In P " + n);
      }
  }

  class Q extends P {
      public Q () {
          super();
          System.out.println("In Q");
      }
      public Q (int n) {
          this();
          System.out.println("In Q " + n);
      }
  }

  public class OOP_26 {
    public static void main(String[] args) {
        Q obj1 = new Q();
        Q obj2 = new Q(5);

        P obj3 = new P();
        P obj4 = new P(6);

    }
}
