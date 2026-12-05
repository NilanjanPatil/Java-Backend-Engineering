  package OOP;

  class Aircraft {

      String model;
      int seats;

      public String toString() {
          return "Model:- " + model + " | " + "Seats:- " + seats;
      }

      public boolean equals(Aircraft that ) {
          if (this.model.equals(that.model) && this.seats == that.seats) {
              return true;
          }
          else
              return false;
      }
  }

  public class OOP_42 {
    public static void main(String[] args) {

        Aircraft obj1 = new Aircraft();
        obj1.model = "Airbus A321 neo";
        obj1.seats = 244;

        Aircraft obj2 = new Aircraft();
        obj2.model = "Boeing 737 MAX 10";
        obj2.seats = 230;

        boolean result = obj1.equals(obj2);
        System.out.println(result);



    }
}
