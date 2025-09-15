import Classes.NewThread;

public class Challenge {public static void main(String[] args) {
    Thread newThread = new NewThread();

    Runnable oddRunnable = () -> {
        try {
            for (int i = 1; i <= 9; i += 2) {
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Odd  interrupted!");
                    break;
                }
                System.out.println("Odd: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Odd stopped due to interrupt.");
        }
    };
    Thread oddThread = new Thread(oddRunnable);

    newThread.start();
    oddThread.start();

    try {
        Thread.sleep(2000);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    newThread.interrupt();
}
}