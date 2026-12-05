package OOP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employees implements Comparable<Employees> {

    String name;
    int salary;

    @Override
    public String toString() {
        return "name:- " + name + "," + " Salary:- " + salary;
    }


    public Employees(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employees that) {

        if (this.salary > that.salary)
            return 1;

        else
            return -1;
    }
}

public class OOP_94 {
    public static void main(String[] args) {

        List<Employees> emp = new ArrayList<>();
        emp.add(new Employees("Sahil", 115000));
        emp.add(new Employees("Bhushan", 75000));
        emp.add(new Employees("Shubham", 85000));
        emp.add(new Employees("Nikhil", 72000));

        Collections.sort(emp);

        for (Employees e : emp)
            System.out.println(e);

    }
}
