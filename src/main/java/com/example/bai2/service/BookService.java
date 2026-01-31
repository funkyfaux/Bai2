package com.example.bai2.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bai2.model.Book;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>(List.of(
        new Book(1, "To Kill a Mockingbird", "Harper Lee"),
        new Book(2, "1984", "George Orwell"),
        new Book(3, "The Great Gatsby", "F. Scott Fitzgerald")
    ));
    public List<Book> getAllBooks() {
        return books;
    }
    public Book getBookById(int id) {
        return books.stream().filter(book -> book.getId() == id).findFirst().orElse(null);
    }
    public void addBook(Book book) {
        books.add(book);
    }
    public void updateBook(int id, Book updatedBook) {
        Book book = getBookById(id);
        if (book != null) {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
        }
    }
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}