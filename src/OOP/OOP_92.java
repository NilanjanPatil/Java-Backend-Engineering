package OOP;

import java.util.*;

public class OOP_92 {
    public static void main(String[] args) {

        Comparator<Integer> com = new Comparator<Integer>() {
            @Override
            public int compare(Integer i, Integer j) {

                if (i%10 > j%10)
                return 1;

                else
                    return -1;
            }
        };

        List<Integer> nums = new ArrayList<>();
        nums.add(30);
        nums.add(25);
        nums.add(35);
        nums.add(40);

        Collections.sort(nums, com);

        System.out.println(nums);
    }
}
