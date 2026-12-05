  package OOP;

  // Encapsulation
  class Human {
    private int age = 25;
     private String name = "Nilanjan";

    public int getAge()
    {
        return age;
    }

    public String getName()
    {
        return name;
    }
}

  public class OOP_7 {
    public static void main(String[] args) {

        Human obj = new Human();
       // obj.age = 25;
       // obj.name = "Nilanjan";

        System.out.println("Name:- " + obj.getName() + " | " + "Age:- " + obj.getAge());

    }
}
