  package OOP;
  class SciCalc extends AdvCalc { // Inheritance (Multi Level)
      public double Power(int n1, int n2) {
          return Math.pow(n1,n2);
      }
  }

  public class OOP_21 {
    public static void main(String[] args) {
        SciCalc obj = new SciCalc();
        int r1 = obj.Add(4,2);
        int r2 = obj.Sub(4,2);
        int r3 = obj.Multi(4,2);
        int r4 = obj.Div(4,2);
        double r5 = obj.Power(4, 2);

        System.out.println("Addition:- " + r1 + " | " + "Substraction:- " + r2 + " | " + "Multiplication:- " + r3 + " | " + "Division:- " + r4 + " | " + "Power:- " + r5);
    }
}
