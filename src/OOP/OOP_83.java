package OOP;
// Collection API, Collection, Collections

import java.util.ArrayList;
import java.util.Collection;

public class OOP_83 {
    public static void main(String[] args) {

        Collection<Integer> nums = new ArrayList<Integer>();
        nums.add(5);
        nums.add(10);
        nums.add(15);
        nums.add(20);

        System.out.println(nums);

        for (int n : nums)
        {
            System.out.println(n);
        }

        System.out.println(nums);

    }
}
