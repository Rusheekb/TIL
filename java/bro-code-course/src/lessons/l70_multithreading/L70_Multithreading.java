package lessons.l70_multithreading;

public class L70_Multithreading{
    public static void main(String[] args) {
        
        Thread thread1 = new Thread(new MyRunnable("Ping"));
        Thread thread2 = new Thread(new MyRunnable("Pong"));

        System.out.println("Game Start");

        thread1.start();
        thread2.start();

        try{
            thread1.join();
            thread2.join();
        } catch (InterruptedException e){
            System.out.println("Main Thread was Interrupted");
        }

        System.out.println("Game Over");

    }
}
