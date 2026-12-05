package OOP;

import java.util.Arrays;
import java.util.List;

public class OOP_96 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(2,4,6,8,10);

        // Good
        for (int i=0; i<nums.size(); i++)
            System.out.println(nums.get(i));

        // Better
        for (int n : nums)
            System.out.println(n);

        // Best
        nums.forEach(System.out::println);
    }
}
