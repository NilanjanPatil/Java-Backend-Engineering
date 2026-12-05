package OOP;

import java.util.Arrays;
import java.util.List;

public class OOP_101 {
    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(15,30,45,60);

       int result = nums.stream()
                        .filter(n -> n%2==0)
                        .map(n -> n*2)
                        .reduce(0,(a,b) -> a+b);

        System.out.println(result);



    }
}
