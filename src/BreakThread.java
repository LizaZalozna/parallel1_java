import java.util.Random;

public class BreakThread implements Runnable {

    private final MainThread[] threads;
    private final Random random = new Random();

    public BreakThread(MainThread[] threads) {
        this.threads = threads;
        new Thread(this).start();
    }

    @Override
    public void run() {
        try {
            shuffleArray(threads);

            for (MainThread t : threads) {
                int delay = random.nextInt(2000);
                Thread.sleep(delay);

                t.stopThread();
                System.out.println("Stopped thread " + t.getName() +
                        " after " + delay + " ms");
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void shuffleArray(MainThread[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            MainThread temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }
}