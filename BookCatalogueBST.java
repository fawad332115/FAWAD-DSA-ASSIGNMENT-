package v4;

import java.util.ArrayList;
import java.util.List;

/** Recursive Binary Search Tree keyed on ISBN. */
public class BookCatalogueBST {

    private static class Node {
        Book book;
        Node left, right;
        Node(Book b) { book = b; }
    }

    private Node root;

    public void insert(Book b) { root = insert(root, b); }

    private Node insert(Node n, Book b) {
        if (n == null) return new Node(b);
        int c = b.getIsbn().compareTo(n.book.getIsbn());
        if (c < 0) n.left = insert(n.left, b);
        else if (c > 0) n.right = insert(n.right, b);
        else n.book = b; // same ISBN: replace
        return n;
    }

    public Book search(String isbn) { return search(root, isbn); }

    private Book search(Node n, String isbn) {
        if (n == null) return null;
        int c = isbn.compareTo(n.book.getIsbn());
        if (c == 0) return n.book;
        return c < 0 ? search(n.left, isbn) : search(n.right, isbn);
    }

    public List<Book> inOrder() {
        List<Book> out = new ArrayList<>();
        walk(root, out);
        return out;
    }

    private void walk(Node n, List<Book> out) {
        if (n == null) return;
        walk(n.left, out);
        out.add(n.book);
        walk(n.right, out);
    }
}
