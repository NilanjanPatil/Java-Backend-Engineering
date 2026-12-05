package OOP;

public class OOP_69 {
    public static void main(String[] args) {

        int nums[] = new int[5];
        nums[0] = 1;
        nums[1] = 2;
        nums[2] = 3;
        nums[3] = 4;
        nums[4] = 5;

        for (int i = 0; i < 5; i++)
            System.out.println(nums[i]);



        try {
            System.out.println(nums[5]);
        }
        catch (Exception e)
        {
            System.out.println("Stay in your limit...!! " + e);
        }


    }
}
