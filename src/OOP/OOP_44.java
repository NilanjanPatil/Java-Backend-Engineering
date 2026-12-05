  package OOP;

  import java.util.Objects;

  class Customer {

      String name;
      int id;

      @Override
      public boolean equals(Object o) {
          if (o == null || getClass() != o.getClass())
              return false;
          Customer customer = (Customer) o;
          return id == customer.id && Objects.equals(name, customer.name);
      }

      @Override
      public String toString() {
          return "Customer{" + "name='" + name + '\'' + ", id=" + id + '}';
      }

      @Override
      public int hashCode() {
          return Objects.hash(name, id);
      }
  }

  public class OOP_44 {
      public static void main(String[] args) {

          Customer obj1 = new Customer();
          obj1.name = "Sahil";
          obj1.id = 4466;

          Customer obj2 = new Customer();
          obj2.name = "Sahil";
          obj2.id = 4466;

          System.out.println(obj1);
          System.out.println(obj2);

          boolean result = obj1.equals(obj2);
          System.out.println(result);

          System.out.println(obj1.equals(obj2));

      }
}
