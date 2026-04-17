package com.example.librarydemo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.librarydemo.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1. Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System!";
    }

    // 2. Total books count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3. Sample book price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4. List of book titles
    @GetMapping("/books")
    public List<String> books() {
        return Arrays.asList("Java Programming", "Spring Boot Guide", "Data Structures");
    }

    // 5. Book details using path variable
    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Details of Book with ID: " + id;
    }

    // 6. Search book using request parameter
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book titled: " + title;
    }

    // 7. Author name using path variable
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by author: " + name;
    }

    // 8. Add book using POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // 9. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}