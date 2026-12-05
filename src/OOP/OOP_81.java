package OOP;

class Counter_1
{   int count;
    public void increment()
    {
        count++;
    }
}

public class OOP_81 {
    public static void main(String[] args) throws InterruptedException {

        Counter_1 c1 = new Counter_1();

        Runnable obj1 = () ->
        {
            for (int i=1; i<=1000; i++)
            {
                c1.increment();
            }
        };

        Runnable obj2 = () ->
        {
          for (int i=1; i<=1000; i++)
          {
              c1.increment();
          }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c1.count);
    }
}
