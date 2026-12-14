package my.work.demo.virtual;

public class VThread {
    static void main() throws InterruptedException {
        System.out.println("Thread: " + Thread.currentThread().getName());

        Runnable runnable = () -> {
            try {
                Thread.sleep(200);
                System.out.println("Thread: " + Thread.currentThread());

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        var virtualThread = Thread.startVirtualThread(runnable);
        virtualThread.join();

        System.out.println("Thread: " + Thread.currentThread().getName());
    }
}
