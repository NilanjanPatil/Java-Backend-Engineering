
  //-------NSP Bank-------//

  package Basics;

  import java.util.Scanner;

  public class Basics_Project {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 1500000;
        int minbalance = 3000;
        int originalpin = 1406;
        long accno = 14623203665L;

        System.out.println("Enter Your PIN: ");
        int enteredpin = sc.nextInt();

        if (enteredpin != originalpin) {
            System.out.println("Wrong PIN. Access Denied.");
            return;
        }
        while (true) {
            System.out.println("\n  ----- N S P  B A N K -----  ");
            System.out.println("[1] Check Balance" + "  [2] Deposit");
            System.out.println("[3] Withdraw" + "       [4] Exit");

            int choise = sc.nextInt();

            switch (choise) {
                case 1:
                    System.out.println("Current Balance: " + balance);
                    break;

                case 2:
                    System.out.println("Enter Deposit Amount: ");
                    double deposit = sc.nextDouble();
                    balance += deposit;
                    System.out.println("Deposit Successful...!! ");
                    System.out.println("Rs. " + deposit + " Credited To Your A/C " + accno + ". Available Balance Rs. " + balance + " - NSP Bank");
                    break;

                case 3:
                    System.out.println("Enter Withdraw Amount: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw > balance - minbalance) {

                        System.out.println("Withdrawal Failed...!!");
                        System.out.println("Minimum balance of Rs 3000 shall be maintained to keep account active");
                        return;

                    } else {
                        balance -= withdraw;
                        System.out.println("Withdrawal Successful...!!");
                        System.out.println("Rs. " + withdraw + " Debited From Your A/C " + accno + ". Available Balance Rs. " + balance + " - NSP Bank");
                    }
                    break;

                case 4:
                    System.out.println("Thank You");
                    return;

                default:
                    System.out.println("Invalid Choice");
                    return;

            }
        }

    }
}
