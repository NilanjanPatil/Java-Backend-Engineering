package OOP;

class Name implements Runnable {
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println("Nilanjan");

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class SurName implements Runnable {
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println("Patil");

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}

public class OOP_79 {
    public static void main(String[] args) {

        Runnable obj1 = new Name();
        Runnable obj2 = new SurName();


        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

    }
}
