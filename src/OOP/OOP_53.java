  package OOP;

  abstract class Interceptor_650 {

      public abstract void show();
      public abstract void ride();
  }

  public class OOP_53 {
    public static void main(String[] args) {

        Interceptor_650 obj = new Interceptor_650() {
            @Override
            public void show() {
                System.out.println("Showing Interceptor-650....");
            }

            @Override
            public void ride() {
                System.out.println("Riding On Interceptor-650....");
            }
        };

        obj.show();
        obj.ride();
    }
}
