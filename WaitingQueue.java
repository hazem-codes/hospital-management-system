import java.util.LinkedList;
import java.util.Queue;

public class WaitingQueue {

    private Queue<Patient> queue = new LinkedList<>();

    public void enqueue(Patient p) {
        queue.add(p);
        System.out.println(p.getName() + " added to waiting queue.");
    }

    public Patient dequeue() {
        if (queue.isEmpty()) {
            System.out.println("Waiting queue is empty.");
            return null;
        }
        Patient p = queue.poll();
        System.out.println(p.getName() + " called from waiting queue.");
        return p;
    }

    public boolean isEmpty() { return queue.isEmpty(); }
    public int size()        { return queue.size(); }

    public void display() {
        if (queue.isEmpty()) { System.out.println("Waiting queue is empty."); return; }
        int i = 1;
        for (Patient p : queue)
            System.out.println("  " + i++ + ". " + p);
    }
}