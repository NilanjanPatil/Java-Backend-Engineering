  package OOP;
  // Interfaces

  interface Cpp {

      void write();
      void compile();
  }

  class Code implements Cpp { // class - interface -> implements
      public void write() {
          System.out.println("Writing The Code....");
      }

      public void compile() {
          System.out.println("Compiling The Code....");
      }
  }

  public class OOP_54 {
      public static void main(String[] args) {

          Cpp obj = new Code();

          obj.write();
          obj.compile();

      }
}
