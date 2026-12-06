package counter;

public class CounterDemo {

    private static final int N = 4;
    private static final int M = 100_000;

    public static void main(String[] args)
            throws InterruptedException {

        ViewCounter counter = new ViewCounter();

        Thread[] threads = new Thread[N];

        for (int i = 0; i < N; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < M; j++) {
                    counter.add();
                }
            });

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Expected: " + N * M);
        System.out.println("Actual: " + counter.getCount());
        System.out.println("Lost: " + (N * M - counter.getCount()));
    }
}