  package OOP;

  @FunctionalInterface
  interface Subtract {
      int subtract(int i, int j);
  }

  public class OOP_67 {
      public static void main(String[] args) {

          Subtract obj = (i, j) -> i - j; // lambda expression

          int result = obj.subtract(12, 7);

          System.out.println(result);
      }
 }
