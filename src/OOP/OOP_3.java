  package OOP;

  class calculator
  {
      int num = 5;

      // Method Overloading
      public int Add(int n1, int n2) {
          return n1 + n2;
      }

      public double Add(double d1, double d2) {
          return d1 + d2;
      }

      public float Add(float f1, float f2) {
          return f1 + f2;
      }
  }


public class OOP_3 {
    public static void main(String[] args) {

        calculator calc = new calculator();
        calculator calc1 = new calculator();

        int r1 = calc.Add(455, 566);
        double r2 = calc.Add(25.50, 30.55);
        float r3 = calc.Add(5.50f, 6.45f);

        calc1.num = 8;

        System.out.println(r1 +  " | "  +  r2 +  " | "  + r3);
        System.out.println(calc.num);
        System.out.println(calc1.num);


    }
}
