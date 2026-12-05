package OOP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class OOP_77 {
    public static void main(String[] args) throws  IOException {

        int num;

        try( BufferedReader br = new BufferedReader(new InputStreamReader(System.in)))   // try with resources
        {

            num = Integer.parseInt(br.readLine());
            System.out.println(num);
        }

    }
}
