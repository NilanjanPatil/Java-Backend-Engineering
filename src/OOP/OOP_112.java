package OOP;
// LVTI:- Local Variable Type Inference

import java.util.Arrays;

public class OOP_112 {
    public static void main(String[] args) {

        int a = 5;
        var b = 10;

        String var = "Nilanjan";

        int[] nums = new int[5];
        nums[0] = 1;
        nums[1] = 2;
        nums[2] = 3;
        nums[3] = 4;
        nums[4] = 5;

        var days  = new int[7];

        var obj = new Car();




        System.out.println(a);
        System.out.println(b);
        System.out.println(var);
        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(days));

    }
}
