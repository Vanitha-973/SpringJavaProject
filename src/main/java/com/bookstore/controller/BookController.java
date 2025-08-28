package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    // Home page - Dashboard
    @GetMapping("/")
    public String home(Model model) {
        List<Book> allBooks = bookService.getAllBooks();
        List<Book> lowStockBooks = bookService.getBooksWithLowStock(5);
        Long totalBooks = bookService.getTotalBooksInStock();
        BigDecimal totalValue = bookService.getTotalInventoryValue();

        model.addAttribute("books", allBooks);
        model.addAttribute("lowStockBooks", lowStockBooks);
        model.addAttribute("totalBooks", totalBooks != null ? totalBooks : 0);
        model.addAttribute("totalValue", totalValue != null ? totalValue : BigDecimal.ZERO);
        return "index";
    }

        // Handle "/books" and "/books/" as dashboard entry points
        @GetMapping({"/books", "/books/"})
        public String booksRoot() {
            return "redirect:/";
        }

    // Show all books
    @GetMapping("/books/list")
    public String listBooks(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "books/list";
    }

    // Show book details
    @GetMapping("/books/{id}")
    public String showBook(@PathVariable Long id, Model model) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            return "books/show";
        }
        return "redirect:/books/";
    }

    // Show form to add new book
    @GetMapping("/books/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    // Add new book
    @PostMapping("/books/add")
    public String addBook(@Valid @ModelAttribute("book") Book book, 
                         BindingResult result, 
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "books/form";
        }

        // Check if ISBN already exists
        if (bookService.bookExistsByIsbn(book.getIsbn())) {
            result.rejectValue("isbn", "error.book", "A book with this ISBN already exists");
            return "books/form";
        }

        bookService.saveBook(book);
        redirectAttributes.addFlashAttribute("success", "Book added successfully!");
        return "redirect:/";
    }

    // Show form to edit book
    @GetMapping("/books/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            return "books/form";
        }
        return "redirect:/";
    }

    // Update book
    @PostMapping("/books/{id}/update")
    public String updateBook(@PathVariable Long id, 
                           @Valid @ModelAttribute("book") Book book, 
                           BindingResult result, 
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "books/form";
        }

        Book updatedBook = bookService.updateBook(id, book);
        if (updatedBook != null) {
            redirectAttributes.addFlashAttribute("success", "Book updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Book not found!");
        }
        return "redirect:/";
    }

    // Delete book
    @PostMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = bookService.deleteBook(id);
        if (deleted) {
            redirectAttributes.addFlashAttribute("success", "Book deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Book not found!");
        }
        return "redirect:/";
    }

    // Search books
    @GetMapping("/books/search")
    public String searchBooks(@RequestParam("keyword") String keyword, Model model) {
        List<Book> books = bookService.searchBooks(keyword);
        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);
        return "books/search";
    }

    // Show books with low stock
    @GetMapping("/books/low-stock")
    public String showLowStockBooks(Model model) {
        List<Book> lowStockBooks = bookService.getBooksWithLowStock(5);
        model.addAttribute("lowStockBooks", lowStockBooks);
        return "books/low-stock";
    }

    // Show available books
    @GetMapping("/books/available")
    public String showAvailableBooks(Model model) {
        List<Book> availableBooks = bookService.getAvailableBooks();
        int totalAvailable = availableBooks.stream().mapToInt(Book::getQuantity).sum();
        java.math.BigDecimal totalValue = availableBooks.stream()
            .map(book -> book.getPrice().multiply(java.math.BigDecimal.valueOf(book.getQuantity())))
            .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);
        model.addAttribute("books", availableBooks);
        model.addAttribute("totalAvailable", totalAvailable);
        model.addAttribute("totalValue", totalValue);
        return "books/available";
    }

    // Update book quantity
    @PostMapping("/books/{id}/quantity")
    public String updateQuantity(@PathVariable Long id, 
                               @RequestParam("quantity") Integer quantity, 
                               RedirectAttributes redirectAttributes) {
        boolean updated = bookService.updateBookQuantity(id, quantity);
        if (updated) {
            redirectAttributes.addFlashAttribute("success", "Quantity updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Book not found!");
        }
        return "redirect:/books/" + id;
    }
} 