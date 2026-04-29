public class Main {
    public static void main(String[] args) {

        int n = 7;
        MainThread[] threads = new MainThread[n];

        for (int i = 0; i < n; i++) {
            threads[i] = new MainThread(i + 1);
        }

        new BreakThread(threads);
    }
}