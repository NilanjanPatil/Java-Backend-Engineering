  package OOP;

  abstract class Bullet_350 {

      public abstract void show();
  }

  public class OOP_52 {
    public static void main(String[] args) {

        Bullet_350 obj = new Bullet_350() {
            @Override
            public void show() {
                System.out.println("Showing Bullet-350....");
            }
        };

        obj.show();
    }
}
