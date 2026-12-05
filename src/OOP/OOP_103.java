package OOP;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class OOP_103 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(25,50,100,125);

        Stream<Integer> filteredValues = nums.parallelStream()
                .filter(n -> n%2==0);

        filteredValues.forEach(System.out::println);
    }
}
