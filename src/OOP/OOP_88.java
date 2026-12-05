package OOP;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class OOP_88 {
    public static void main(String[] args) {

        Set<Integer> nums = new TreeSet<>(); // Gives a sorted values
        nums.add(55);
        nums.add(44);
        nums.add(33);
        nums.add(22);
        nums.add(11);

        System.out.println(nums);

        // UsE
        for (int n : nums)
            System.out.println(n);


        //OR
        Iterator<Integer> values = nums.iterator();

        while (values.hasNext())
            System.out.println(values.next());
    }
}
