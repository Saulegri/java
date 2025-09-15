public class Example_1 {

    public static void main(String[] args) {

    var currentThread = Thread.currentThread();
    System.out.println("Current thread name: " + currentThread.getClass().getName());

    System.out.println(currentThread);

    printThread(currentThread);

    currentThread.setName("Monday afternoon");
    currentThread.setPriority(Thread.MAX_PRIORITY);

    printThread(currentThread);

}

    public static void printThread(Thread thread) {
        System.out.println("-------------------------------");
        System.out.println("Thread ID: " + thread.getId());
        System.out.println("Thread name: " + thread.getName());
        System.out.println("Thread priority: " + thread.getPriority());
        System.out.println("Thread state: " + thread.getState());
        System.out.println("Thread Group: " + thread.getThreadGroup());
        System.out.println("Thread is alive: " + thread.isAlive());
        System.out.println("-------------------------------");
    }
}
