package com.heritier.biblioteque.services;

import com.heritier.biblioteque.entity.Book;
import com.heritier.biblioteque.repository.BookRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
//    Ajout d'un livre
    public void addBook(Book book){
        bookRepository.save(book);
    }
//    Modification partielle d'un livre
    public void alterBook(long id, @NonNull Map<String, Object> updates){
        Book book = getBookById(id);
        if (updates.containsKey("title")){
            book.setTitle((String) updates.get("title"));
        }
        if (updates.containsKey("author")){
            book.setAuthor((String) updates.get("author"));
        }
        bookRepository.save(book);
    }
//    Modifier la disponibillité livre
    void changeDisponibillity(@NonNull Book book, boolean dispo){
        book.setAvailable(dispo);
        bookRepository.save(book);
    }
//    Suppression d'un livre
    public void dropBook(Long id){
        Book book = getBookById(id);
        if (!book.isAvailable()){
            bookRepository.deleteById(id);
        }else{
            throw new RuntimeException("Livre en cours d'emprunt");
        }
    }
//    Lecture des livres
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getBookById(Long id){
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Livre introuvable"));
    }

    public List<Book> getBookByAuthor(String auteur){
        return bookRepository.findByAuthor(auteur);
    }

    public Optional<Book> getBookByTitle(String titre){
        return bookRepository.findByTitle(titre);
    }

    public List<Book> getAvailableBooks(){
        return bookRepository.findByAvailableTrue();
    }



}
