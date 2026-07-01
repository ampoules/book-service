package com.example.ampouless.service;

import com.example.ampouless.dto.BookCreateDto;
import com.example.ampouless.dto.BookUpdateStatusDto;
import com.example.ampouless.entity.Book;
import com.example.ampouless.enums.ReadStatus;
import com.example.ampouless.exception.BookNotFoundException;
import com.example.ampouless.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    @Transactional(readOnly = true)
    public Book findById(Long bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> {
                    log.warn("Book with id: {} not found", bookId);
                    return new BookNotFoundException("Book not found: " + bookId);
                });
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional
    public Book save(BookCreateDto dto) {
        Book book = Book.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .genre(dto.getGenre())
                .readStatus(ReadStatus.NOT_STARTED)
                .build();

        Book saved = bookRepository.save(book);
        log.debug("Book {} was saved", saved.getTitle());
        return saved;
    }

    @Transactional
    public Book updateStatus(Long bookId, BookUpdateStatusDto dto) {
        Book bookToUpdate = findById(bookId);
        bookToUpdate.setReadStatus(dto.getStatus());

        Book updatedBook = bookRepository.save(bookToUpdate);
        log.debug("Book with id:{} was updated on status {}", bookId, updatedBook.getReadStatus());
        return updatedBook;
    }

    public void delete(Long bookId) {
        bookRepository.deleteById(bookId);
        log.info("Book with id: {} was deleted", bookId);
    }
}
