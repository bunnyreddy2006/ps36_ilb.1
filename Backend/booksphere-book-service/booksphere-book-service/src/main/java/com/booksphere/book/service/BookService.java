package com.booksphere.book.service;

import com.booksphere.book.entity.Book;
import com.booksphere.book.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book addBook(Book book) {
        book.setId(null); // Ensure a new auto-increment ID is generated in PostgreSQL
        if (book.getTotalCopies() > 0 && book.getAvailableCopies() == 0) {
            book.setAvailableCopies(book.getTotalCopies());
        }
        book.setAvailable(book.getAvailableCopies() > 0);
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book existingBook = bookRepository.findById(id).orElse(null);

        if (existingBook == null) {
            book.setId(id);
            return bookRepository.save(book);
        }

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setCategory(book.getCategory());
        existingBook.setDescription(book.getDescription());
        existingBook.setCover(book.getCover());
        existingBook.setAvailable(book.isAvailable());
        existingBook.setTotalCopies(book.getTotalCopies());
        existingBook.setAvailableCopies(book.getAvailableCopies());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setPublishedYear(book.getPublishedYear());
        existingBook.setRating(book.getRating());

        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
        }
    }
}
