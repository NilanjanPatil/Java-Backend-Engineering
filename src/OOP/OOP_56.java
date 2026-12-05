  package OOP;

  interface Lodge {
      void checkIn();
      void checkOut();
  }

  interface Restaurant {
      void orderFood();
      void payBill();
  }

  class Hotel implements Lodge, Restaurant {
      public void checkIn() {
          System.out.println("Checked In at Hotel");
      }

      public void orderFood() {
          System.out.println("Ordering Chicken Biryani");
      }

      public void payBill() {
          System.out.println("Bill Paid");
      }

      public void checkOut() {
          System.out.println("Checked Out from Hotel");
      }
  }

  public class OOP_56 {
    public static void main(String[] args) {
        Lodge obj1;
        obj1 = new Hotel();

        Restaurant obj2;
        obj2 = new Hotel();

        obj1.checkIn();
        obj2.orderFood();
        obj2.payBill();
        obj1.checkOut();

    }
}
