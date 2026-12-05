package OOP;
// Threads

class Thread1 extends Thread {
    public void run() {
        for (int i=1; i<=100; i++) {
            System.out.println("Hii");

            try {
                Thread.sleep(10);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Thread2 extends Thread {
    public void run() {
        for (int i=1; i<=100; i++) {
            System.out.println("Hello");

            try {
                Thread.sleep(10);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class OOP_78 {
    public static void main(String[] args) {

        Thread1 obj1 = new Thread1();
        Thread2 obj2 = new Thread2();

        // Priority range in Threads:- 1 To 10
        // Default Priority:- 5

        System.out.println(obj1.getPriority());

        obj2.setPriority(5);

        obj1.setPriority(Thread.MAX_PRIORITY); // 1

        obj2.setPriority(Thread.MIN_PRIORITY); // 1

        obj1.setPriority(Thread.NORM_PRIORITY); // 5


        obj1.start();

        try {
            Thread.sleep(5);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        obj2.start();
    }
}
