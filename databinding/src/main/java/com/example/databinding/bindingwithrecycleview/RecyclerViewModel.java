package com.example.databinding.bindingwithrecycleview;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewModel {

    public List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            Book book = new Book("A" + i, "123", "hhh");
            books.add(book);
        }
        return books;
    }
}
