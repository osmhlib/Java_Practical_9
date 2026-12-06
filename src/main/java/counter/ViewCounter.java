package counter;

public class ViewCounter {

    private int count = 0;

    public synchronized void add() {
        count++;
    }

    public int getCount() {
        return count;
    }
}