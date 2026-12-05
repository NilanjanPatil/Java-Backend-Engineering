  package OOP;

  final class Calculate { // Now Inheritance Is Not Possible
      public void show() {
          System.out.println("Calculate");
      }
      public void add(int a, int b) {
          System.out.println(a+b);
      }
  }



  public class OOP_39 {
    public static void main(String[] args) {

        Calculate obj1 = new Calculate();
        obj1.show();
        obj1.add(4, 6);





    }
}
