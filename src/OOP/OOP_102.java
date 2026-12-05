package OOP;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class OOP_102 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(22,11,44,33);

        Stream<Integer> sortedValues = nums.stream()
                .sorted();


        sortedValues.forEach(System.out::println);
    }
}
