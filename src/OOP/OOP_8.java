  package OOP;

  // Encapsulation
  class Car
  {
      private int price;
      private String name;

      public int getPrice()
      {
          return price;
      }

      public void setPrice(int a)
      {
          price = a;
      }

      public String getName()
      {
          return name;
      }

      public void setName(String n)
      {
          name = n;
      }

  }

  public class OOP_8 {
    public static void main(String[] args) {

        Car obj = new Car();

        obj.setPrice(7000000);
        obj.setName("Toyota Fortuner");

        System.out.println("Model:- " + obj.getName() + " | " + "Price:- " + obj.getPrice());

    }
}
