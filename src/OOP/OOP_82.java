package OOP;

class Counter_2
{
    int count;
    public synchronized void increment()
    {
        count++;
    }
}

public class OOP_82 {
    public static void main(String[] args) throws InterruptedException {

        Counter_2 c2 = new Counter_2();

        Runnable obj1 = () -> {
            for (int i=1; i<=1000; i++) {
                c2.increment();
            }
        };

        Runnable obj2 = () -> {
            for (int i=1; i<=1000; i++) {
                c2.increment();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c2.count);

    }
}
