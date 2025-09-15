package Classes;

public class NewThread extends Thread {
    @Override
    public void run() {
        try {
            for (int i = 2; i <= 10; i += 2) {
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Even interrupted!");
                    break;
                }
                System.out.println("Even: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Even stopped due to interrupt.");
        }
    }
}