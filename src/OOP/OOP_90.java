package OOP;

import java.util.HashMap;
import java.util.Map;

public class OOP_90 {
    public static void main(String[] args) {

        Map<String, Integer> students = new HashMap<>();
        students.put("Nilanjan", 1);  // (Key, Value)
        students.put("Makrand", 2);  // (Key, Value)
        students.put("Bhumi", 3);   // (Key, Value)
        students.put("Gauri", 4);  // (Key, Value)
        students.put("Bhumi", 1); // (Key, Value)

        System.out.println(students);

        System.out.println(students.get("Bhumi"));

        System.out.println(students.keySet());

        for (String key : students.keySet())
            System.out.println(key + " : " + students.get(key));


    }
}
