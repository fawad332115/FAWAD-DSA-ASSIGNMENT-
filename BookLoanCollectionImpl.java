package v2;

import v1.Loan;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/*
 * I chose java.util.LinkedList<Loan>.
 *
 * ArrayList: get(i) and set(i) are O(1), add at the end is amortised O(1),
 * but add or remove at the front or middle is O(n) because elements shift.
 * LinkedList: add/remove at the ends, or at a node an iterator already holds,
 * is O(1), but get(i) is O(n) as it must walk node by node.
 * Searching by member is O(n) in both.
 *
 * LoanTrack's main changes are issuing a loan and returning one found while
 * scanning the list. Using an Iterator, LinkedList removes the matching node in
 * O(1) with no shifting, whereas ArrayList pays an O(n) shift on each return.
 * Both searches cost O(n) anyway, so LinkedList avoids the extra shifting cost
 * and never needs array resizing. Its drawbacks are higher memory per element
 * and worse cache locality, which I accept because I never use get(i).
 */
public class BookLoanCollectionImpl {

    private final List<Loan> loans = new LinkedList<>();

    public void issueLoan(Loan l) { loans.add(l); }

    public boolean returnLoan(int loanId) {
        java.util.Iterator<Loan> it = loans.iterator();
        while (it.hasNext()) {
            if (it.next().getLoanId() == loanId) {
                it.remove(); // O(1) unlink on a LinkedList iterator
                return true;
            }
        }
        return false;
    }

    public Loan[] findByMember(String memberId) {
        List<Loan> hits = new ArrayList<>();
        for (Loan l : loans) {
            if (l.getMemberId().equals(memberId)) hits.add(l);
        }
        return hits.toArray(new Loan[0]);
    }

    public int size() { return loans.size(); }
    public boolean isEmpty() { return loans.isEmpty(); }

    public List<Loan> view() { return new ArrayList<>(loans); }
}
