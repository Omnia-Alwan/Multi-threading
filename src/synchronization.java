/*

class counter implements Runnable{
    private int cnt=0;
    public  void setCnt(int c){
        cnt=c;
    }
    public  int getcnt(){
        return cnt;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+" counter before inc "+getcnt());
        synchronized (this){
            setCnt(this.getcnt() + 1);
        }
        System.out.println(Thread.currentThread().getName()+" counter after inc "+getcnt());

    }
}

public class synchronization {

    int x=1;
    static int y=1;
    public static void main(String[] args){
        */
/*Runnable r1= (synchronization::decy);
        Runnable r2=(synchronization::decx);
        Thread t1=new Thread(r1);
        Thread t2=new Thread(r2);
        Thread t3=new Thread(r1);

        t1.start();t2.start();t3.start();*//*

        counter cn=new counter();
        synchronization s=new synchronization();
        synchronization s2=new synchronization();
        Runnable r1= (s::print);
        Thread t1=new Thread(cn);
        Thread t3=new Thread(cn);
        Thread t2= new Thread(cn);
        Thread t4=new Thread(cn);
        Thread t5=new Thread(cn);
        t1.start();t3.start();
        t2.start();t4.start();t5.start();
    }
    public synchronized void print(){
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName()+" op-"+i);
        }
    }
    public synchronized static void decy(){
        if(y>0){

            System.out.println(Thread.currentThread().getName() +": y decremented successfully");
            y--;
        }else{
            System.out.println("y is already zero sorry "+Thread.currentThread().getName());
        }
    }
    public synchronized void decx(){
        if(x>0){
                System.out.println(Thread.currentThread().getName() + ": x decremented successfully");
                x--;

        }else{
            System.out.println("x is already zero sorry "+Thread.currentThread().getName());
        }
    }

}
*/
import java.io.*;
import java.util.concurrent.atomic.AtomicInteger;

// A Class used to send a message
class Sender {
    public void send(String msg)
    {
        System.out.println("Sending " + msg);  // Changed to print without new line
        try {
            Thread.sleep(100);
        }
        catch (Exception e) {
            System.out.println("Thread  interrupted.");
        }
        System.out.println(msg + "Sent");  // Improved output format
    }
}

// Class for sending a message using Threads
class ThreadedSend extends Thread {
    private String msg;
    Sender sender;

    // Receives a message object and a string message to be sent
    ThreadedSend(String m, Sender obj)
    {
        msg = m;
        sender = obj;
    }

    public void run()
    {

        // Only one thread can send a message at a time.
        synchronized (sender)
        {
            // Synchronizing the send object
            sender.send(msg);
            /*Sending Hi
            Hi Sent
            Sending Bye
            Bye Sent*/
        }
        //sender.send(msg);
        /*Sending Hi
        Sending Bye
        Bye Sent
        Hi Sent*/
    }
}

// Driver class
public class synchronization {
    public static void main(String args[])
    {
        Sender send = new Sender();
        ThreadedSend S1 = new ThreadedSend("Hi ", send);
        ThreadedSend S2 = new ThreadedSend("Bye ", send);

        // Start two threads of ThreadedSend type
        S1.start();
        S2.start();

        // Wait for threads to end
        try {
            S1.join();
            S2.join();
        }
        catch (Exception e) {
            System.out.println("Interrupted");
        }
    }
}