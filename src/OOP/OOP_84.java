package OOP;

import java.util.ArrayList;
import java.util.Collection;

public class OOP_84 {
    public static void main(String[] args) {

        Collection nums = new ArrayList();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);

        for (Object n : nums) {
            int num = (Integer) n;
            System.out.println(num * 2);
        }
    }
}
