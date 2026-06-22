
	package com.library_management_system.controller;

	import java.util.List;
	import jakarta.validation.Valid;
	import org.springframework.web.bind.annotation.*;
	import org.springframework.data.domain.Page;
	import org.springframework.web.bind.annotation.RequestParam;
import com.library_management_system.dto.BookDTO;
import com.library_management_system.entity.Book;
	import com.library_management_system.service.BookService;

	@RestController
	@RequestMapping("/books")
	public class BookController {

	    private final BookService bookService;

	    public BookController(BookService bookService) {
	        this.bookService = bookService;
	    }

	    @PutMapping("/{id}")
	    public Book updateBook(@PathVariable Long id, @Valid @RequestBody Book book) {
	        return bookService.updateBook(id, book);
	    }

	    @GetMapping
	    public Page<Book> getAllBooks(
	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "5") int size,
	            @RequestParam(defaultValue = "title") String sortBy) {

	        return bookService.getAllBooks(page, size, sortBy);
	    }
	    @GetMapping("/{id}")
	    public Book getBookById(@PathVariable Long id) {
	        return bookService.getBookById(id);
	    }
	    @PostMapping
	    public String addBook(@RequestBody BookDTO bookDTO) {

	        System.out.println(bookDTO.getTitle());
	        System.out.println(bookDTO.getAuthor());

	        return "Book DTO Received";
	    }
	    @DeleteMapping("/{id}")
	    public String deleteBook(@PathVariable Long id) {
	        bookService.deleteBook(id);
	        return "Book deleted successfully";
	    }
	    // Temporary DTO test API
	    @PostMapping("/dto-test")
	    public String testDto(@RequestBody BookDTO bookDTO) {
	        return "DTO Working";
	    }
	    @GetMapping("/dto-test")
	    public BookDTO testBookDto() {

	        Book book = new Book();

	        book.setId(1L);
	        book.setTitle("Java Basics");
	        book.setAuthor("James Gosling");
	        book.setIsbn("ISBN1001");
	        book.setAvailable(true);

	        BookDTO dto = new BookDTO();

	        dto.setTitle(book.getTitle());
	        dto.setAuthor(book.getAuthor());

	        return dto;
	    }
	}

