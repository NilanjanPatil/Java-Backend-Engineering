package OOP;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class OOP_100 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(10,20,30,40);

        Stream<Integer> s1 = nums.stream();

        int result = s1.reduce(0, (a,b) -> a+b);
        System.out.println(result);
    }
}
