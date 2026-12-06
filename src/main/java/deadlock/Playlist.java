package deadlock;

public class Playlist {

    private final int id;
    private int tracks;

    public Playlist(int id, int tracks) {
        this.id = id;
        this.tracks = tracks;
    }

    public int getId() {
        return id;
    }

    public int getTracks() {
        return tracks;
    }

    public static void transfer(Playlist from, Playlist to)
            throws InterruptedException {

        Playlist first = from.id < to.id ? from : to;
        Playlist second = from.id < to.id ? to : from;

        synchronized (first) {

            System.out.println(
                    Thread.currentThread().getName()
                            + " locked playlist " + first.id
            );

            Thread.sleep(50);

            synchronized (second) {

                if (from.tracks > 0) {
                    from.tracks--;
                    to.tracks++;
                }

                System.out.println(
                        Thread.currentThread().getName()
                                + " transferred a track"
                );
            }
        }
    }
}