package com.example.ampouless.service;

import com.example.ampouless.dto.BookCreateDto;
import com.example.ampouless.dto.BookUpdateStatusDto;
import com.example.ampouless.entity.Book;
import com.example.ampouless.enums.ReadStatus;
import com.example.ampouless.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public Book findById(Long bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found" + bookId));
    }

    @Transactional
    public Book save(BookCreateDto dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setReadStatus(ReadStatus.NOT_STARTED);

        return bookRepository.save(book);
    }

    @Transactional
    public Book updateStatus(Long bookId, BookUpdateStatusDto dto) {
        Book bookToUpdate = findById(bookId);
        bookToUpdate.setReadStatus(dto.getStatus());

        return bookRepository.save(bookToUpdate);

    }

    public void delete(Long bookId) {
        bookRepository.deleteById(bookId);
    }

    @Transactional
    public List<Book> findAll() {
        return bookRepository.findAll();
    }
}
