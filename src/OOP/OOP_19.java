  package OOP;

  class Calc {
      public int Add(int n1, int n2) {
          return n1 + n2;
      }
      public int Sub(int n1, int n2) {
          return n1 - n2;
      }
  }

  public class OOP_19 {
    public static void main(String[] args) {
        Calc obj = new Calc();
        int r1 = obj.Add(4, 5);
        int r2 = obj.Sub(8, 7);

        System.out.println(r1 + " | " + r2);

    }
}
