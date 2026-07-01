package com.example.ampouless.controller;

import com.example.ampouless.dto.BookCreateDto;
import com.example.ampouless.dto.BookUpdateStatusDto;
import com.example.ampouless.entity.Book;
import com.example.ampouless.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping(path = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Book>> getAllBooks() {
       return ResponseEntity.status(HttpStatus.OK).body(bookService.findAll());
    }

    @GetMapping(path = "/{bookId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Book> getBookById(@PathVariable(name = "bookId") Long bookId) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.findById(bookId));
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Book> createBook(@RequestBody BookCreateDto bookCreateDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.save(bookCreateDto));
    }

    @PatchMapping(path = "/{bookId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Book> updateStatus(
            @PathVariable(name = "bookId") Long bookId,
            @RequestBody BookUpdateStatusDto dto
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.updateStatus(bookId, dto));
    }

    @DeleteMapping(path = "/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable(name = "bookId") Long bookId) {
        bookService.delete(bookId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}