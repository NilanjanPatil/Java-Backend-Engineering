package OOP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Students {


    String name;
    int age;

    @Override
    public String toString() {
        return "Name:- " + name + "," + " Age:- " + age;
    }

    public Students(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class OOP_93 {
    public static void main(String[] args) {

        Comparator<Students> com = (Students i, Students j) -> i.age > j.age ? 1: -1;


        List<Students> studs = new ArrayList<>();
        studs.add(new Students("Nilanjan", 25));
        studs.add(new Students("Gauri", 21));
        studs.add(new Students("Makrand", 20));
        studs.add(new Students("Bhumi", 16));

       // System.out.println(studs);

        Collections.sort(studs, com);

        for (Students s : studs)
            System.out.println(s);

    }
}
