package OOP;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class OOP_87 {
    public static void main(String[] args) {

        Set<Integer> nums = new HashSet<>(); // Can't have a repeated values
        nums.add(11);
        nums.add(20);
        nums.add(13);
        nums.add(33);
        nums.add(22);
        nums.add(13);

        System.out.println(nums);


        // USE
        for (int n : nums)
            System.out.println(n);


        // OR
        Iterator<Integer> values = nums.iterator();

        while (values.hasNext())
            System.out.println(values.next());


    }
}
