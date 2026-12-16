import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class BoardingQueue {
    // Regular passengers wait in a normal queue (first in, first out)
    private Queue<Passenger> regularQueue = new LinkedList<>();

    // VIP passengers wait in a priority queue, ordered by Ticket ID
    private PriorityQueue<Passenger> vipQueue =
            new PriorityQueue<>(new Comparator<Passenger>() {
                @Override
                public int compare(Passenger a, Passenger b) {
                    return a.getTicketId().compareTo(b.getTicketId());
                }
            });

    public void addPassenger(Passenger p) {
        if (p.isVip()) {
            vipQueue.add(p);
        } else {
            regularQueue.add(p);
        }
    }

    // VIP passengers board first
    public Passenger boardNext() {
        if (!vipQueue.isEmpty()) {
            return vipQueue.poll();
        }
        if (!regularQueue.isEmpty()) {
            return regularQueue.poll();
        }
        return null; // nobody is waiting
    }
}