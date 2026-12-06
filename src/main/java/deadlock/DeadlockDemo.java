package deadlock;

public class DeadlockDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Playlist first = new Playlist(1, 10);
        Playlist second = new Playlist(2, 20);

        Thread t1 = new Thread(() -> {
            try {
                Playlist.transfer(first, second);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Transfer-1");

        Thread t2 = new Thread(() -> {
            try {
                Playlist.transfer(second, first);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Transfer-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Playlist 1: " + first.getTracks());
        System.out.println("Playlist 2: " + second.getTracks());
        System.out.println("Transfers completed");
    }
}