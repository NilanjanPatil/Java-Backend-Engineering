  package OOP;
  // try-catch

  public class OOP_68 {
      public static void main(String[] args) {

          int i = 0;
          int j = 0;

          try
          {
              j = 5 / i;
          }
          catch (Exception e)
          {
              System.out.println("Cannot divide by zero...!! " + e);
          }

          System.out.println(j);

          
      }
  }
