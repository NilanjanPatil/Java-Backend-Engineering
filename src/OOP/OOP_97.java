package OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class OOP_97 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(5,10,15,20);

        Stream<Integer> s1 = nums.stream();

        s1.forEach(System.out::println);

        try {
            s1.forEach(System.out::println);
        }
        catch (Exception e) {
            System.out.println("You can use Stream only once - " + e);
        }
    }
}
