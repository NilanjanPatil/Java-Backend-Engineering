package OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Doctor {

    private String name;
    private int age;

    public Doctor() {

    }

    public Doctor(String name) {
        this.name = name;

    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return " Name:- " + name + "," + " Age:- " + age;
    }
}

public class OOP_111 {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Nisarg", "Sachin", "Mineet");

        List<Doctor> doctors = new ArrayList<>();

       doctors = names.stream()
               .map(Doctor::new) // Constructor reference
               .toList();

        System.out.println(doctors);

    }
}

