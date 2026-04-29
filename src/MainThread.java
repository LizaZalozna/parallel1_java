public class MainThread extends Thread {
    private final int id;
    private volatile boolean canBreak = false;

    public MainThread(int id) {
        this.id = id;
        new Thread(this).start();
    }

    public void stopThread() {
        canBreak = true;
    }

    @Override
    public void run() {
        long sum = 0;
        long current = 0;
        long count = 0;

        while (!canBreak) {
            sum += current;
            current += id;
            count++;
        }

        System.out.println(id + " | sum = " + sum + " | count = " + count);
    }
}