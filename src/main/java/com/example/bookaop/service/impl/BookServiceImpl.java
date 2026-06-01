package com.example.bookaop.service.impl;

import com.example.bookaop.entity.Book;
import com.example.bookaop.exception.ResourceNotFoundException;
import com.example.bookaop.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final List<Book> books = new ArrayList<>();

    private Long currentId = 1L;

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book findById(Long id) {

        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found with id: " + id
                        ));
    }

    @Override
    public Book save(Book book) {

        book.setId(currentId++);

        books.add(book);

        return book;
    }

    @Override
    public Book update(Long id, Book updatedBook) {

        Book existingBook = findById(id);

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());

        return existingBook;
    }

    @Override
    public void delete(Long id) {

        Book book = findById(id);

        books.remove(book);
    }
}