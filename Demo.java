package v3;

import v1.Loan;

public class Demo {
    public static void main(String[] args) {
        LoanManager m = new LoanManager();
        m.issueLoan(new Loan(1, "ann", "i1", 3));
        m.issueLoan(new Loan(2, "bob", "i2", 9));
        m.issueLoan(new Loan(3, "cat", "i3", 15));

        System.out.println("== undo ==");
        System.out.println("undo on empty stack: " + m.undoLastReturn());
        m.returnAndRecord(1);
        m.returnAndRecord(2);
        System.out.println("size after 2 returns: " + m.size());
        System.out.println("undo -> " + m.undoLastReturn() + " (expect #2)");
        System.out.println("undo -> " + m.undoLastReturn() + " (expect #1)");
        System.out.println("undo -> " + m.undoLastReturn() + " (expect null)");
        System.out.println("size: " + m.size());

        System.out.println("== reservations (FIFO) ==");
        for (String name : new String[]{"zoe", "yan", "xia", "wes"}) m.reserve("i1", name);
        for (int i = 0; i < 5; i++) System.out.println("serve -> " + m.nextInLine("i1"));
        System.out.println("(expect zoe, yan, xia, wes, null)");

        System.out.println("== recursion ==");
        System.out.println("overdue on day 10 = " + m.countOverdue(10) + " (expect 2)");
        System.out.println("overdue on day 1 = " + m.countOverdue(1) + " (expect 0)");
        System.out.println("overdue on day 99 = " + m.countOverdue(99) + " (expect 3)");
    }
}
