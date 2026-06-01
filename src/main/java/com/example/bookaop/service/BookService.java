package com.example.bookaop.service;

import com.example.bookaop.entity.Book;

import java.util.List;

public interface BookService {

    List<Book> findAll();

    Book findById(Long id);

    Book save(Book book);

    Book update(Long id, Book book);

    void delete(Long id);
}