package OOP;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class OOP_98 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(3,6,9,12);

        Stream<Integer> s1 = nums.stream();

        Stream<Integer> s2 = s1.filter(n -> n%2==0);

        s2.forEach(System.out::println);



    }
}
