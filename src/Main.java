import java.lang.invoke.CallSite;
import java.util.concurrent.Callable;

class myT extends Thread{
    public myT(String name){
        super(name);
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+" is running");
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int x=2;
    static int y=1;
    static int cnt=0;
    public static void main(String[] args) throws InterruptedException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        /*System.out.println(Thread.currentThread().getName());
        Thread.currentThread().setName("Omnia's main thread");
        System.out.println(Thread.currentThread().getName());*/
        /*Thread t1= new Thread(()->{
            for (int i = 0; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
            }
        });
        System.out.println("main thread before t1 start()");
        t1.start();
        System.out.println("main thread before t1 join()");
        t1.join();
        System.out.println("main thread after t1 join()");*/



       /* Runnable r1= ()->{
            System.out.println(Thread.currentThread().getName()+" counter before inc "+getcnt());
            setcnt(cnt+1);
            System.out.println(Thread.currentThread().getName()+" counter after inc "+getcnt());
        };
        Runnable r2=(Main::decy);
        Thread t0=new Thread(r1);
        Thread.yield();*/
        //before join(), main thread finishes before t1. with join(), main thread waits until
        // all threads are finished to proceed
        /*Thread t0=new Thread(r1);
        Thread t1=new Thread(r1,"omnia");
        Thread t2=new Thread(r1);
        *//*Thread t3=new Thread("r1");
        Thread t4=new Thread(r1);*//*
        myT t= new myT("consThread");
        t.start();t.join();
        t0.start();t1.start();t2.start();*//*t3.start();t4.start();*//*
        t0.join(); t1.join();t2.join();*//*t3.join();t4.join();*/

        Runnable r1= (Main::decy);
        Runnable r2=(Main::decx);
        Thread t1=new Thread(r1);
        Thread t2=new Thread(r2);
        Thread t3=new Thread(r1);

        t1.start();t2.start();t3.start();

        //System.out.println(t1.getPriority()+" "+t0.getPriority());
        System.out.println("main thread finished");



    }
    public static void decy(){
        if(y>0){

            System.out.println(Thread.currentThread().getName() +": y decremented successfully");
            y--;
        }else{
            System.out.println("y is already zero sorry "+Thread.currentThread().getName());
        }
    }
    public static void decx(){
        if(x>0){

            System.out.println(Thread.currentThread().getName() +": x decremented successfully");
            x--;
        }else{
            System.out.println("x is already zero sorry "+Thread.currentThread().getName());
        }
    }
    public static void setcnt(int c){
        cnt=c;
    }
    public static int getcnt(){
        return cnt;
    }
}