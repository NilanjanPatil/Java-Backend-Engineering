package OOP;

import java.util.Hashtable;
import java.util.Map;

public class OOP_91 {
    public static void main(String[] args) {

        Map<String, Integer> students = new Hashtable<>();
        students.put("Nilanjan", 1);
        students.put("Makrand", 2);
        students.put("Bhumi", 3);
        students.put("Gauri", 4);

        System.out.println(students);

        System.out.println(students.get("Nilanjan"));

        System.out.println(students.keySet());

        for (String key : students.keySet())
            System.out.println(key + " : " + students.get(key));
    }
}
