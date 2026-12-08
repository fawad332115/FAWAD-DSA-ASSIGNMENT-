package v4;

import java.util.HashMap;

public class BookCatalogueMap {
    private final HashMap<String, Book> books = new HashMap<>();

    public void insert(Book b) { books.put(b.getIsbn(), b); }

    public Book search(String isbn) { return books.get(isbn); }
}
