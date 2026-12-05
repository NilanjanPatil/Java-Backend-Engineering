  package OOP;

  class Employee
  {
      // static variables
    static int id;
    static String name;
    static int salary;
    static String department;

    public static void show() // static method
    {
        System.out.println("ID:- " + id + " | " + "Name:- " + name + " | " + "Salary:- " + salary + " | " + "Department:- " + department);
    }
 }

  public class OOP_14 {
    public static void main(String[] args) {
        Employee.id = 6530;
        Employee.name = "Salman";
        Employee.salary = 1500000;
        Employee.department = "Finance";

        Employee.show();
    }
 }
