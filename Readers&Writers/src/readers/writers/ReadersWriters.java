package readers.writers;

import java.util.concurrent.Semaphore;

public class ReadersWriters 
{

    static int readercount = 0;
    static int writercount = 0;
    
    static Semaphore x = new Semaphore(1);
    static Semaphore y = new Semaphore(1);
    static Semaphore z = new Semaphore(1);
    static Semaphore readersem = new Semaphore(1);
    static Semaphore writersem = new Semaphore(1);
    
    public static void main(String[] args)
    {
        Reader reader = new Reader();
        Writer writer = new Writer();
        Thread t1 = new Thread(reader);
        Thread t2 = new Thread(writer);
        Thread t3 = new Thread(reader);
        Thread t4 = new Thread(writer);
        Thread t5 = new Thread(reader);
        Thread t6 = new Thread(writer);
        Thread t7 = new Thread(reader);
        Thread t8 = new Thread(writer);
        Thread t9 = new Thread(reader);
        Thread t10 = new Thread(writer);
        t1.start();
        t1.setName("Thread1");
        t2.start();
        t2.setName("Thread2");
        t3.start();
        t3.setName("Thread3");
        t4.start();
        t4.setName("Thread4");
        t5.start();
        t5.setName("Thread5");
        t6.start();
        t6.setName("Thread6");
        t7.start();
        t7.setName("Thread7");
        t8.start();
        t8.setName("Thread8");
        t9.start();
        t9.setName("Thread9");
        t10.start();
        t10.setName("Thread10");
    }
    
    static class Reader implements Runnable
    {
        @Override
        public void run()
        {
            try
            {
                z.acquire();
                readersem.acquire();
                x.acquire();
                readercount++;
                if(readercount == 1)
                    writersem.acquire();
                x.release();
                readersem.release();
                z.release();
                Thread.sleep(1000);
                System.out.println("Reader : " + Thread.currentThread().getName() + " Finished Working!");
                x.acquire();
                readercount--;
                if(readercount == 0)
                    writersem.release();
                x.release();
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
    
    static class Writer implements Runnable
    {
        @Override
        public void run()
        {
            try
            {
                y.acquire();
                writercount++;
                if(writercount == 1)
                    readersem.acquire();
                y.release();
                writersem.acquire();
                Thread.sleep(1000);
                System.out.println("Writer : " + Thread.currentThread().getName() + " Finished Working!");
                writersem.release();
                y.acquire();
                writercount--;
                if(writercount == 0)
                    readersem.release();
                y.release();
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }  
}