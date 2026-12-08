package v4;

import v1.Loan;
import java.util.PriorityQueue;

/** Min-heap by dueDate: the smallest due date (longest overdue) is at the top. */
public class OverdueHeap {
    private final PriorityQueue<Loan> heap =
            new PriorityQueue<>((a, b) -> Integer.compare(a.getDueDate(), b.getDueDate()));

    public void add(Loan l) { heap.offer(l); }

    public Loan peekMostOverdue() { return heap.peek(); }
}
