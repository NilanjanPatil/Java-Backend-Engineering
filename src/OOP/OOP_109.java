package OOP;

import java.util.Arrays;
import java.util.List;

public class OOP_109 {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Nilanjan", "Makrand", "Gauri", "Bhumi");

        List<String> uNames = names.stream()
                .map(String::toUpperCase)  // Method reference
                .toList();

        System.out.println(uNames);

        uNames.forEach(System.out::println);

    }
}
