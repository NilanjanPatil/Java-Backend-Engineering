  package OOP;

  @FunctionalInterface
  interface Program {

      void start(int time);
  } // 9970333923

  public class OOP_64 {
    public static void main(String[] args) {

       Program obj = new Program() {

           public void start(int time) {
               System.out.println("The Program Starts At " + time + ":00 AM");
           }
       };

       obj.start(8);

    }
}
