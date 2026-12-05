  package OOP;

  // Encapsulation
  class Truck
  {
      private int price;
      private String Model;

      public int getPrice() {
          return price;
      }

      public void setPrice(int price) {
          this.price = price;
      }

      public String getModel() {
          return Model;
      }

      public void setModel(String model) {
          this.Model = model;
      }
  }

  public class OOP_9 {
    public static void main(String[] args) {

        Truck obj = new Truck();
        obj.setPrice(10000000);
        obj.setModel("Tata Signa 4932.T");

        System.out.println("Model:- " + obj.getModel() + " | " + "Price:- " + obj.getPrice());

    }
}
