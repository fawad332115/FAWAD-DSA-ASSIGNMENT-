package v3;

import v1.Loan;
import v2.BookLoanCollectionImpl;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

/** Version 3 features layered on the Version 2 collection-based store. */
public class LoanManager extends BookLoanCollectionImpl {

    private final Stack<Loan> undoStack = new Stack<>();
    private final Map<String, Queue<String>> waitLists = new HashMap<>();

    /** Return a loan and remember it for undo. */
    public boolean returnAndRecord(int loanId) {
        Loan found = null;
        for (Loan l : view()) {
            if (l.getLoanId() == loanId) { found = l; break; }
        }
        if (found == null) return false;
        returnLoan(loanId);
        undoStack.push(found);
        return true;
    }

    public Loan undoLastReturn() {
        if (undoStack.empty()) return null;
        Loan l = undoStack.pop();
        issueLoan(l);
        return l;
    }

    public void reserve(String isbn, String memberId) {
        waitLists.computeIfAbsent(isbn, k -> new LinkedList<>()).add(memberId);
    }

    /** FIFO: first member who reserved is served first. */
    public String nextInLine(String isbn) {
        Queue<String> q = waitLists.get(isbn);
        return (q == null) ? null : q.poll();
    }

    public int countOverdue(int today) {
        return overdueFrom(view(), 0, today);
    }

    // Base case: start == list size -> nothing left to check, so 0.
    // Recursive case: (loan at start overdue ? 1 : 0) + overdueFrom(list, start + 1).
    private int overdueFrom(List<Loan> list, int start, int today) {
        if (start == list.size()) return 0;
        return (list.get(start).getDueDate() < today ? 1 : 0) + overdueFrom(list, start + 1, today);
    }
}
