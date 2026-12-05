  package OOP;
  class X {
      public void show() {
          System.out.println("Show 1");
      }
      public void config() {
          System.out.println("In Config");
      }
  }
  class Y extends X {
      public void show() { // Method Overriding
          System.out.println("Show 2");
      }

  }

  public class OOP_27 {
    public static void main(String[] args) {
        Y obj = new Y();

        obj.show();
        obj.config();

    }
}
