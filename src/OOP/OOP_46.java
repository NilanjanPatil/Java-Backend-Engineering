  package OOP;
  // Wrapper Class - Autoboxing and Unboxing

  public class OOP_46 {
    public static void main(String[] args) {

        int num = 7;

        Integer num1; // Wrapper Class

        num1 = num; // Auto-boxing

        int num2 = num1; // Auto-Unboxing

        System.out.println(num);
        System.out.println(num1);
        System.out.println(num2);


        String str = "15";
        int i = Integer.parseInt(str); // String to int conversion Using Wrapper Class Method
        System.out.println(i*2);

    }
}
