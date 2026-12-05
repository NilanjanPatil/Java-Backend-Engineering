package OOP;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class OOP_89 {
    public static void main(String[] args) {

        Set<Integer> nums = new LinkedHashSet<>(); // Gives values in order
        nums.add(22);
        nums.add(33);
        nums.add(44);
        nums.add(55);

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
