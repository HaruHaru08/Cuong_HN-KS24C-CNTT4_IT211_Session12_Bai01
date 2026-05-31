package com.example.it211_session12_bai01.service;

import com.example.it211_session12_bai01.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    public List<Book> getAll() {
        return books;
    }

    public Optional<Book> getById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book create(Book book) {
        book.setId(nextId++);
        books.add(book);
        return book;
    }

    public Optional<Book> update(Long id, Book book) {
        return getById(id).map(existing -> {
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            existing.setPrice(book.getPrice());
            return existing;
        });
    }

    public boolean delete(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}
