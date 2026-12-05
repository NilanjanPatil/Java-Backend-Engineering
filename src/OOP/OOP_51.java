  package OOP;

  class GT_650 {

      public void show() {
          System.out.println("Showing GT-650....");
      }
  }

  public class OOP_51 {
    public static void main(String[] args) {

        GT_650 obj = new GT_650() {  // Anonymous inner class
            public void show() {
                System.out.println("Showing Interceptor-650....");
            }
        };

        obj.show();

        System.out.println(obj.getClass().getName());
    }
}
