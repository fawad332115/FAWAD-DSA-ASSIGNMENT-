package v1;

/** Array-backed list of active loans. No java.util collections used. */
public class BookLoanList {
    private static final int DEFAULT_CAPACITY = 4;

    private Loan[] items;
    private int count;

    public BookLoanList() { this(DEFAULT_CAPACITY); }

    public BookLoanList(int capacity) {
        items = new Loan[capacity < 1 ? 1 : capacity];
    }

    public void issueLoan(Loan l) {
        if (l == null) throw new IllegalArgumentException("loan must not be null");
        if (count == items.length) {
            Loan[] copy = new Loan[items.length * 2];
            System.arraycopy(items, 0, copy, 0, count);
            items = copy;
        }
        items[count++] = l;
    }

    public boolean returnLoan(int loanId) {
        int idx = -1;
        for (int i = 0; i < count && idx < 0; i++) {
            if (items[i].getLoanId() == loanId) idx = i;
        }
        if (idx < 0) return false;
        System.arraycopy(items, idx + 1, items, idx, count - idx - 1);
        items[--count] = null;
        return true;
    }

    public Loan[] findByMember(String memberId) {
        Loan[] tmp = new Loan[count];
        int n = 0;
        for (int i = 0; i < count; i++) {
            if (items[i].getMemberId().equals(memberId)) tmp[n++] = items[i];
        }
        Loan[] out = new Loan[n];
        System.arraycopy(tmp, 0, out, 0, n);
        return out;
    }

    public int size() { return count; }
    public boolean isEmpty() { return count == 0; }
    public int capacity() { return items.length; }
}
