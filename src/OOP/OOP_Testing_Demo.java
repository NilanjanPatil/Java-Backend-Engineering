package OOP;
// Testing Demo

class TestCalc {

    public double multiply(double num1, double num2) {
        return num1 * num2;
    }

    public double divide(double num1, double num2) {
        return num1 / num2;
    }
}

public class OOP_Testing_Demo {
    public static void main(String[] args) {

        TestCalc c = new TestCalc();
        double result1 = c.multiply(10,5);
        double result2 = c.divide(10,5);

        if (result1== 50 && result2 == 2) {
            System.out.println("Test-1: Passed " + "-|-" + " Test-2: Passed");
        } else if (result1 != 50 && result2 == 2) {
            System.out.println("Test-1: Failed " + "-|-" + " Test-2: Passed");

        } else if (result1 == 50 && result2 != 2) {
            System.out.println("Test-1: Passed " + "-|-" + " Test-2: Failed");

        }
        else {
            System.out.println("Test-1: Failed " + "-|-" + " Test-2: Failed");
        }
        System.out.println();
        System.out.println("Output:");
        System.out.println(result1);
        System.out.println(result2);
    }
}

