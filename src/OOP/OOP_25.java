  package OOP;
  class D {
      public D() { // Super Class
          super();
          System.out.println("In D");
      }
      public D(int n) {
          super();
          System.out.println("In D " + n);
      }
  }

  class E extends D { // Sub Class
      public E() {
          super();
          System.out.println("In E");
      }
      public E(int n) {
          super();
          System.out.println("In E " + n);
      }
  }

  public class OOP_25 {
    public static void main(String[] args) {
        E obj1 = new E();
        E obj2 = new E(2);

        D obj3 = new D();
        D obj4 = new D(4);


    }
}
