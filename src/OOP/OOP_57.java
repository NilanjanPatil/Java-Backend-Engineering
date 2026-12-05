  package OOP;

  interface Cardio {

      void run();
      void cycling();
  }

  interface Strength {

      void benchPress();
      void deadLift();
  }

  interface Workout extends Cardio, Strength { // interface - interface -> extends

      void fullBodyWorkout();
  }

  class GymFreak implements Workout {
      public void run() {
          System.out.println("Running.... 5km Done!");
      }

      public void cycling() {
          System.out.println("Cycling.... 10km Done!");
      }

      public void benchPress() {
          System.out.println("Bench Press - 80kg Lifted!");
      }

      public void deadLift() {
          System.out.println("Deadlift - 100kg Lifted!");
      }

      public void fullBodyWorkout() {
          System.out.println("Full Body Workout Completed!");
      }
  }

  public class OOP_57 {
      public static void main(String[] args) {

          Cardio obj1;
          obj1 = new GymFreak();

          Strength obj2;
          obj2 = new GymFreak();

          Workout obj3;
          obj3 = new GymFreak();

          obj1.run();
          obj1.cycling();

          obj2.benchPress();
          obj2.deadLift();

          obj3.fullBodyWorkout();

      }
  }
