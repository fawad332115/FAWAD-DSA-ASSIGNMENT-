package v2;

import v1.Loan;
import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        System.out.println("-- BookLoanLinkedList --");
        BookLoanLinkedList a = new BookLoanLinkedList();
        a.issueLoan(new Loan(1, "ann", "i1", 10));
        a.issueLoan(new Loan(2, "bob", "i2", 11));
        a.issueLoan(new Loan(3, "ann", "i3", 12));
        System.out.println("size=" + a.size() + " ann=" + Arrays.toString(a.findByMember("ann")));
        System.out.println("return 3(head)=" + a.returnLoan(3) + " return 1(tail)=" + a.returnLoan(1)
                + " return 9=" + a.returnLoan(9));
        System.out.println("size=" + a.size() + " empty=" + a.isEmpty());

        System.out.println("-- BookLoanCollectionImpl (LinkedList) --");
        BookLoanCollectionImpl b = new BookLoanCollectionImpl();
        b.issueLoan(new Loan(1, "ann", "i1", 10));
        b.issueLoan(new Loan(2, "bob", "i2", 11));
        b.issueLoan(new Loan(3, "ann", "i3", 12));
        System.out.println("size=" + b.size() + " ann=" + Arrays.toString(b.findByMember("ann")));
        System.out.println("return 2=" + b.returnLoan(2) + " return 9=" + b.returnLoan(9));
        System.out.println("size=" + b.size() + " empty=" + b.isEmpty());
    }
}
