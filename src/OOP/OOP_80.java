package OOP;

public class OOP_80 {
    public static void main(String[] args) {

        Runnable obj1 = new Runnable()  {
            @Override
            public void run() {
                for (int i=1; i<=5; i++) {
                    System.out.println("Car");

                    try {
                        Thread.sleep(1000);
                    }
                    catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        Runnable obj2 = new Runnable() {
            @Override
            public void run() {
                for (int i=1; i<=5; i++) {
                    System.out.println("Bike");

                    try {
                        Thread.sleep(1000);
                    }
                    catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}
