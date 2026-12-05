package OOP;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class OOP_99 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(1,2,3,4);

        Stream<Integer> s1 = nums.stream();

        Stream<Integer> s2 = s1.map(n -> n*2);

        s2.forEach(System.out::println);
    }
}
