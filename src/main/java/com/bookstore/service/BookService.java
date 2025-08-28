package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Get book by ISBN
    public Optional<Book> getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    // Save book
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    // Update book
    public Book updateBook(Long id, Book bookDetails) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setTitle(bookDetails.getTitle());
            book.setAuthor(bookDetails.getAuthor());
            book.setDescription(bookDetails.getDescription());
            book.setIsbn(bookDetails.getIsbn());
            book.setPrice(bookDetails.getPrice());
            book.setQuantity(bookDetails.getQuantity());
            return bookRepository.save(book);
        }
        return null;
    }

    // Delete book
    public boolean deleteBook(Long id) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        if (optionalBook.isPresent()) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Search books by keyword
    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleOrAuthorContainingIgnoreCase(keyword);
    }

    // Get books by title
    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Get books by author
    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    // Get books with low stock
    public List<Book> getBooksWithLowStock(Integer threshold) {
        return bookRepository.findByQuantityLessThan(threshold);
    }

    // Get books by price range
    public List<Book> getBooksByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return bookRepository.findByPriceBetween(minPrice, maxPrice);
    }

    // Get available books (in stock)
    public List<Book> getAvailableBooks() {
        return bookRepository.findAvailableBooks();
    }

    // Get total books in stock
    public Long getTotalBooksInStock() {
        return bookRepository.getTotalBooksInStock();
    }

    // Get total inventory value
    public BigDecimal getTotalInventoryValue() {
        return bookRepository.getTotalInventoryValue();
    }

    // Update book quantity
    public boolean updateBookQuantity(Long id, Integer newQuantity) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setQuantity(newQuantity);
            bookRepository.save(book);
            return true;
        }
        return false;
    }

    // Check if book exists by ISBN
    public boolean bookExistsByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn).isPresent();
    }
} 