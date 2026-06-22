package com.library_management_system.service;
import com.library_management_system.exception.BookNotFoundException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.library_management_system.entity.Book;
import com.library_management_system.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
@Service
public class BookService {
private final BookRepository bookRepository;
public BookService(BookRepository bookRepository) {
	this.bookRepository = bookRepository;
	
}
public Book addBook(Book book) {
	return bookRepository.save(book);
}
public Page<Book> getAllBooks(int page, int size, String sortBy) {

    Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by(sortBy).ascending()
    );

    return bookRepository.findAll(pageable);
}

public Book getBookById(Long id) {
	return bookRepository.findById(id)
	        .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
}
public Book updateBook(Long id, Book updatedBook) {

    Book existingBook = bookRepository.findById(id).orElse(null);

    if (existingBook == null) {
        return null;
    }

    existingBook.setTitle(updatedBook.getTitle());
    existingBook.setAuthor(updatedBook.getAuthor());
    existingBook.setIsbn(updatedBook.getIsbn());
    existingBook.setAvailable(updatedBook.isAvailable());

    return bookRepository.save(existingBook);
}

public void deleteBook(Long id) {
    bookRepository.deleteById(id);
}
}
