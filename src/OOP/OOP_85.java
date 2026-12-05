package OOP;

import java.util.ArrayList;
import java.util.List;

public class OOP_85 {
    public static void main(String[] args) {

        List<Integer> nums = new ArrayList<>();
        nums.add(2);
        nums.add(4);
        nums.add(6);
        nums.add(8);


        System.out.println(nums);

        System.out.println(nums.get(0));

        System.out.println(nums.indexOf(8));

        for (int n : nums)
            System.out.println(n);
    }
}
