package OOP;

import java.util.ArrayList;
import java.util.List;

public class OOP_86 {
    public static void main(String[] args) {

        List<Integer> nums = new ArrayList<>();
        nums.add(3);
        nums.add(7);
        nums.add(2);
        nums.add(1);
        nums.add(7);

        System.out.println(nums);

        System.out.println(nums.indexOf(7));

        System.out.println(nums.get(1));


        for (int n : nums)
            System.out.println(n);
    }
}
