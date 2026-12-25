import java.io.File;
import java.io.FileOutputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileInputStream;
public class ThreeThreadsReaderAdderDisplayer
{
    static Reader reader = new Reader();
    static Adder adder = new Adder();
    static Displayer displayer = new Displayer();
    static int[] numbers = new int[100];
    static int[] results = new int[50];
    static int count = 0;
    static File file = new File("programfile.dat");
    public static void main(String[] args)
    {
        reader.start();
        adder.start();
        displayer.start();
        reader.interrupt();
    } 
    static class Reader extends Thread
    {
        public synchronized void run()
        {
            FileInputStream f1 = null;
            try
            {
               f1 = new FileInputStream(file);
            }
            catch(FileNotFoundException e){}
            try
            {
                this.wait();
            }
            catch(InterruptedException e){}
            while(count != 50)
            {
                try
                {
                    numbers[count] = f1.read();
                    numbers[count+1] = f1.read();
                }
                catch(IOException e){}
                System.out.println(count + ":thread 1 read the numbers: " +numbers[count] + "," + numbers[count+1]);
                try
                {
                    adder.interrupt();
                    this.wait();
                }
                catch(InterruptedException e){}
            }
        }
    }
    static class Adder extends Thread
    {
        public synchronized void run()
        {
            try{
                this.wait();
            }
            catch(InterruptedException e){}
            while(count != 50)
            {
                results[count] = numbers[count] + numbers[count+1];
                System.out.println(count + ":thread 2 added the numbers: " +numbers[count] + "," + numbers[count+1]);
                try
                {
                    displayer.interrupt();
                    this.wait();
                }
                catch(InterruptedException e){}
            }
        }
    }
    static class Displayer extends Thread
    {
        public synchronized void run()
        {
            try{
                this.wait();
            }
            catch(InterruptedException e){}
            while(count != 50)
            {
                System.out.println(count + ":thread 3 is displaying the result: " + results[count]);
                count++;
                if(count == 50)
                {
                    for(int i = 0;i<50;i++)
                        System.out.print(results[i] + "\t");
                    System.out.println();
                    System.exit(0);
                }
                try
                {
                    reader.interrupt();
                    this.wait();
                }
                catch(InterruptedException e){}
            }
        }
    }
}
