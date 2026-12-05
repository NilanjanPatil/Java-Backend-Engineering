package OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Engineer {

    private String name;
    private int age;

    public Engineer() {

    }

    public Engineer(String name) {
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

public class OOP_110 {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Nilanjan", "Minal", "Supriya");

        List<Engineer> engineers = new ArrayList<>();

        for (String name : names) {
            engineers.add(new Engineer(name));
        }

        System.out.println(engineers);

    }
}
