  package OOP;

  class AdvCalc extends Calc  { // Inheritance (Single Level)
      public int Multi(int n1, int n2) {
          return n1 * n2;
      }
      public int Div(int n1, int n2) {
          return n1 / n2;
      }
  }

  public class OOP_20 {
    public static void main(String[] args) {
        AdvCalc obj = new AdvCalc();
        int r1 = obj.Add(43, 37);
        int r2 = obj.Sub(18, 12);
        int r3 = obj.Multi(12, 5);
        int r4 = obj.Div(45, 9);

        System.out.println("Addition:- " +r1 + " | " + "Substraction:- " + r2 + " | " + "Multiplication:- " + r3 + " | " + "Division:- " + r4);

    }
}
