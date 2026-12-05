  package OOP;
  // Types Of Interfaces - Normal, Functional, Marker

   @FunctionalInterface
  interface Machine {  // Functional Interface

    void start();

  }

  public class OOP_63 {
    public static void main(String[] args) {

      Machine obj = () -> // lambda Expression

        System.out.println("Start Machine");

      obj.start();
    }
}
