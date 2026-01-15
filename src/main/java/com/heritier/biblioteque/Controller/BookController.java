package com.heritier.biblioteque.Controller;

import com.heritier.biblioteque.entity.Book;
import com.heritier.biblioteque.services.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/book")
class BookController {
    private final BookService bookService;

    BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    void addBook(@RequestBody Book book){
        bookService.addBook(book);
    }

    @GetMapping
    List<Book> getAllBook(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    Book getBookById(@PathVariable long id){
        return bookService.getBookById(id);
    }

    @PatchMapping("{id}")
    void alterBook(
            @PathVariable long id,
            @RequestBody Map<String, Object> updates
            ){
        bookService.alterBook(id, updates);
    }

    @DeleteMapping("/{id}")
    void dropBook(@PathVariable long id){
        bookService.dropBook(id);
    }
}
