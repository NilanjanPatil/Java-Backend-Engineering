  package OOP;

  @FunctionalInterface
  interface Show {

      void start(int time);
  }

  public class OOP_65 {
    public static void main(String[] args) {

        Show obj = time -> System.out.println("The Show Starts At " + time + ":00 PM");
        obj.start(7);
    }
  }
