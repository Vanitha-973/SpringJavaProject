package com.bookstore.repository;

import com.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Find books by title (case-insensitive)
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Find books by author (case-insensitive)
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Find books by ISBN
    Optional<Book> findByIsbn(String isbn);

    // Find books with low stock (quantity less than specified amount)
    List<Book> findByQuantityLessThan(Integer quantity);

    // Find books within price range
    List<Book> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    // Find books by title or author (case-insensitive)
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> findByTitleOrAuthorContainingIgnoreCase(@Param("keyword") String keyword);

    // Find books with stock available
    @Query("SELECT b FROM Book b WHERE b.quantity > 0")
    List<Book> findAvailableBooks();

    // Count total books in stock
    @Query("SELECT SUM(b.quantity) FROM Book b")
    Long getTotalBooksInStock();

    // Get total value of inventory
    @Query("SELECT SUM(b.price * b.quantity) FROM Book b")
    BigDecimal getTotalInventoryValue();
} 