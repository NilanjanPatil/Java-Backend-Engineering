  package OOP;

  import java.util.Objects;

  class Gun {

      String category;
      int range;
      int price;

      @Override
      public boolean equals(Object o) {
          if (!(o instanceof Gun gun))
              return false;
          return range == gun.range && price == gun.price && Objects.equals(category, gun.category);
      }

      @Override
      public int hashCode() {
          return Objects.hash(category, range, price);
      }

      public String toString() {
          return "Category:- " + category + " | " + "Range:- " + range + " meters" + " | " + "Price:- " + price + " Lakhs";
      }
  }

  public class OOP_43 {
    public static void main(String[] args) {

        Gun obj1 = new Gun();
        obj1.category = "Pistol";
        obj1.range = 60;
        obj1.price = 3;

        Gun obj2 = new Gun();
        obj2.category = "Rifle";
        obj2.range = 450;
        obj2.price = 7;

        System.out.println(obj1);
        System.out.println(obj2);

        boolean result = obj1.equals(obj2);
        System.out.println(result);

        System.out.println(obj1.equals(obj2));



    }
}
