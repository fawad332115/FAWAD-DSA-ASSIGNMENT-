package v1;

public final class Loan {
    private final int loanId;
    private final String memberId;
    private final String isbn;
    private final int dueDate;

    public Loan(int loanId, String memberId, String isbn, int dueDate) {
        this.loanId = loanId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.dueDate = dueDate;
    }

    public int getLoanId() { return loanId; }
    public String getMemberId() { return memberId; }
    public String getIsbn() { return isbn; }
    public int getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return "[#" + loanId + " " + memberId + " " + isbn + " due:" + dueDate + "]";
    }
}
