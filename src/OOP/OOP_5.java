package OOP;

public class OOP_5 {
    public static void main(String[] args) {



        // 1-D Array

        int[] ar1 = {2, 4, 6, 8};
        for (int i=0; i<4; i++)
        {
            System.out.print("[" + ar1[i] + "]");
        }
        System.out.println();
        System.out.println("[" + ar1[0] + "]");

        System.out.println("------------------");


        int[] ar2 = new int [6];

            ar2[0] = 1;
            ar2[1] = 2;
            ar2[2] = 3;
            ar2[3] = 4;
            ar2[4] = 5;
            ar2[5] = 6;
            System.out.print("[" + ar2[0] + "]");
            System.out.print("[" + ar2[1] + "]");
            System.out.print("[" + ar2[2] + "]");
            System.out.print("[" + ar2[3] + "]");
            System.out.print("[" + ar2[4] + "]");
            System.out.print("[" + ar2[5] + "]");

        System.out.println();
        System.out.println("------------------");


        int[] ar3 = new int[6];
        ar3[0] = 4;
        ar3[1] = 5;
        ar3[2] = 6;
        ar3[3] = 7;

        for (int i=0; i< ar3.length; i++)
        {
            System.out.print("[" + ar3[i] + "]");
        }

        System.out.println();

        System.out.println("------------------");


        int[] ar4 = new int[5];
        ar4 [0] = 1;
        ar4 [1] = 2;
        ar4 [2] = 3;
        ar4 [3] = 4;
        ar4 [4] = 5;

        for (int i=0; i<5; i++)
        {
            System.out.print("[" +ar4[i] + "]");
        }

        System.out.println();

        System.out.println("------------------");


        String[] ar5 = {"Nilanjan", "Makrand", "Ravisha", "Sanjay"};
        System.out.print("[" + ar5[0] + "]");
        System.out.print("[" + ar5[1] + "]");
        System.out.print("[" + ar5[2] + "]");
        System.out.print("[" + ar5[3] + "]");

        System.out.println();
        System.out.println("------------------------------------");



        // 2-D Array

        int[][] arr1 = new int[3][4];

        for (int i=0; i<3; i++)
        {
            for (int j=0; j<4; j++)
            {
                arr1[i][j] = (int)(Math.random() * 10);
                System.out.print("[" + arr1[i][j] + "]");
            }
            System.out.println();
        }

        System.out.println("------------------");

        for (int[] n : arr1)
        {
            for (int m: n)                             // Enhanced For-Loop
            {
                System.out.print("[" + m + "]");
            }
            System.out.println();
        }

        System.out.println("------------------");



        // Jagged Array

        int[][] arr2 = new int[3][];

        arr2[0] = new int[3];
        arr2[1] = new int[2];
        arr2[2] = new int[1];

        for (int i=0; i<arr2.length; i++)
        {
            for (int j=0; j<arr2[i].length; j++)
            {
                arr2[i][j] = (int)(Math.random() * 10);
                System.out.print("[" + arr2[i][j] + "]");
            }
            System.out.println();
        }

        System.out.println("------------------");

        for(int[] n : arr2)
        {
            for (int m: n)
            {
                System.out.print("[" + m + "]");
            }
            System.out.println();
        }

        System.out.println("------------------");



        // 3-D Array

        int[][][] arrr = new int[4][3][2];
        for (int i=0; i<4; i++)
        {
            for (int j=0; j<3; j++)
            {
                for (int k=0; k<2; k++)
                {
                    arrr[i][j][k] = (int)(Math.random() * 10);
                    System.out.print("[" + arrr[i][j][k] + "]");
                }
                System.out.println();
            }

            System.out.println("------------------");
        }

        for (int[][] n : arrr)
        {
            for (int[] m : n)
            {
                for (int o : m)
                {
                    System.out.print("[" + o + "]");
                }
                System.out.println();
            }

            System.out.println("------------------");

           }



        }
     }



