package OOP;

import java.util.Arrays;
import java.util.List;

public class OOP_108 {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Nilanjan", "Makrand", "Gauri", "Bhumi");

        String name = names.stream()
                .filter(str -> str.contains("l"))
                .findFirst()
                .orElse("Not Found");

        System.out.println(name);
    }
}
