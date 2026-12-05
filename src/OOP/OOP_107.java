package OOP;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OOP_107 {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Nilanjan", "Makrand", "Gauri", "Bhumi");

        Optional<String> name = names.stream()
                .filter(str -> str.contains("i"))
                .findFirst();

        System.out.println(name.get());
    }
}
