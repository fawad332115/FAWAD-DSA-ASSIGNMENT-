package v2;

import v1.Loan;

/** Singly linked list with a head pointer; new loans go to the front. */
public class BookLoanLinkedList {

    private static class Node {
        final Loan loan;
        Node next;
        Node(Loan loan, Node next) { this.loan = loan; this.next = next; }
    }

    private Node head;
    private int count;

    // O(1): insert at head
    public void issueLoan(Loan l) {
        head = new Node(l, head);
        count++;
    }

    // O(n): search, then relink
    public boolean returnLoan(int loanId) {
        if (head == null) return false;
        if (head.loan.getLoanId() == loanId) {
            head = head.next;
            count--;
            return true;
        }
        Node cur = head;
        while (cur.next != null) {
            if (cur.next.loan.getLoanId() == loanId) {
                cur.next = cur.next.next;
                count--;
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    // O(n): visit every node
    public Loan[] findByMember(String memberId) {
        Loan[] tmp = new Loan[count];
        int n = 0;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.loan.getMemberId().equals(memberId)) tmp[n++] = cur.loan;
        }
        Loan[] out = new Loan[n];
        System.arraycopy(tmp, 0, out, 0, n);
        return out;
    }

    public int size() { return count; }
    public boolean isEmpty() { return count == 0; }
}
