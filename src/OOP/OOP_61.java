  package OOP;

  class Animal {
      public void makeSound() {
          System.out.println("Animals Communicate Through Sounds");
      }
  }

  class Lion extends Animal {
      @Override
      public void makeSound() {
          System.out.println("RRAAAWWRR... ROOOAAARGH...");
      }
  }

  class Tiger extends Animal {
      @Override
      public void makeSound() {
          System.out.println("AAGGGHH...WWRRRRAAAARRHH...");
      }
  }

  public class OOP_61 {
    public static void main(String[] args) {

        Animal obj;

        obj = new Lion();
        obj.makeSound();

        obj = new Tiger();
        obj.makeSound();

    }
}