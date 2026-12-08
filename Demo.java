package v4;

import v1.Loan;

public class Demo {
    public static void main(String[] args) {
        String[][] data = {{"m5", "Five"}, {"m2", "Two"}, {"m8", "Eight"}, {"m1", "One"}, {"m3", "Three"}};
        BookCatalogueBST bst = new BookCatalogueBST();
        BookCatalogueMap map = new BookCatalogueMap();
        for (String[] d : data) {
            Book b = new Book(d[0], d[1]);
            bst.insert(b);
            map.insert(b);
        }
        System.out.println("BST search m8 = " + bst.search("m8") + ", m9 = " + bst.search("m9"));
        System.out.println("BST in-order = " + bst.inOrder());
        System.out.println("Map search m8 = " + map.search("m8") + ", m9 = " + map.search("m9"));

        OverdueHeap h = new OverdueHeap();
        System.out.println("empty peek = " + h.peekMostOverdue());
        h.add(new Loan(1, "ann", "m1", 40));
        h.add(new Loan(2, "bob", "m2", 7));
        h.add(new Loan(3, "cat", "m3", 22));
        System.out.println("most overdue = " + h.peekMostOverdue() + " (expect due:7)");
    }
}
