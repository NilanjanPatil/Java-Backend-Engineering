package OOP;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class OOP_106 {
    public static void main(String[] args) {

        int size = 11_000;

        List<Integer> nums = new ArrayList<>(size);

        Random ran = new Random();

        for (int i=1; i<=size; i++) {
            nums.add(ran.nextInt(100));
        }


        long startSeq1 = System.currentTimeMillis();
        int sum1 = nums.stream()
                .map(i -> {
                    try {
                        Thread.sleep(1);
                    }
                    catch (Exception e) {

                    }
                    return i * 2;
                })
                .mapToInt(i -> i)
                .sum();
        long endSeq1 = System.currentTimeMillis();


        long startSeq2 = System.currentTimeMillis();
        int sum2 = nums.parallelStream()
                .map(i -> {
                    try {
                        Thread.sleep(1);
                    }
                    catch (Exception e) {

                    }
                    return i * 2;
                })
                .mapToInt(i -> i)
                .sum();
        long endSeq2 = System.currentTimeMillis();


        System.out.println(sum1 + " " + sum2);
        System.out.println("Seq-1: " + (endSeq1 - startSeq1));
        System.out.println("Seq-2: " + (endSeq2 - startSeq2));
    }
}
