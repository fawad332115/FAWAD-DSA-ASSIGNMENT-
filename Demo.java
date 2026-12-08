package v1;

import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        BookLoanList list = new BookLoanList(2);
        System.out.println("isEmpty=" + list.isEmpty() + " capacity=" + list.capacity());

        String[] members = {"ann", "bob", "ann", "cat", "ann", "bob"};
        for (int i = 0; i < members.length; i++) {
            int capBefore = list.capacity();
            list.issueLoan(new Loan(100 + i, members[i], "isbn" + i, 20 + i));
            System.out.println("issue " + (100 + i) + " size=" + list.size()
                    + " cap " + capBefore + "->" + list.capacity()
                    + (capBefore != list.capacity() ? "  RESIZE" : ""));
        }

        System.out.println("ann: " + Arrays.toString(list.findByMember("ann")));
        System.out.println("bob: " + Arrays.toString(list.findByMember("bob")));
        System.out.println("zed: " + Arrays.toString(list.findByMember("zed")));

        System.out.println("return 102 -> " + list.returnLoan(102) + " size=" + list.size());
        System.out.println("return 100 -> " + list.returnLoan(100) + " size=" + list.size());
        System.out.println("return 555 -> " + list.returnLoan(555) + " size=" + list.size());
        System.out.println("ann after: " + Arrays.toString(list.findByMember("ann")));
        System.out.println("isEmpty=" + list.isEmpty());
    }
}
