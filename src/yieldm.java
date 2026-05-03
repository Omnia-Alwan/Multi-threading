public class yieldm {

    public static void main(String[] args){
        /*Thread producer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " producing: " + i);
                Thread.yield(); // Hint to scheduler after each production
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " consuming: " + i);
                Thread.yield(); // Hint to scheduler after each consumption
            }
        }, "Consumer");

        producer.start();
        consumer.start();*/
        // Create threads with different priorities
        Thread lowPriorityThread = new Thread(new Worker(), "Low-Priority");
        Thread normalPriorityThread = new Thread(new Worker(), "Normal-Priority");
        Thread highPriorityThread = new Thread(new Worker(), "High-Priority");

        lowPriorityThread.setPriority(Thread.MIN_PRIORITY);     // 1
        normalPriorityThread.setPriority(Thread.NORM_PRIORITY); // 5
        highPriorityThread.setPriority(Thread.MAX_PRIORITY);    // 10

        lowPriorityThread.start();
        normalPriorityThread.start();
        highPriorityThread.start();
    }
    static class Worker implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 3; i++) {
                System.out.println(Thread.currentThread().getName() + " - Count: " + i);
                Thread.yield(); // May give chance to ANY other thread, not just higher priority
            }
        }
    }
}
