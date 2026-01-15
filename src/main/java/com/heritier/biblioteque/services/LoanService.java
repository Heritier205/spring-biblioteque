package com.heritier.biblioteque.services;

import com.heritier.biblioteque.entity.Loan;
import com.heritier.biblioteque.entity.Book;
import com.heritier.biblioteque.entity.User;
import com.heritier.biblioteque.repository.LoanRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookService bookService;
    private final UserService userService;

    LoanService(LoanRepository loanRepository, BookService bookService, UserService userService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
        this.userService = userService;
    }

//    Ajout d'un emprunt
    public void addLoan(@NonNull Loan loan){
        Book book = bookService.getBookById(loan.getBook().getId());
        User user = userService.getUserByID(loan.getUser().getId());

        if (book.isAvailable()){
            bookService.changeDisponibillity(book, false);
            loan.setInProgress(true);
            loan.setLoanDate(LocalDate.now());
            loanRepository.save(loan);
        }else{
            throw new RuntimeException("Le livre mentioné est déja en couors d'emprunt");
        }
    }
//    Retour emprunt (modification)
    public void returnLoan(long id){
        Loan loan = getLoanById(id);
        Book book = bookService.getBookById(loan.getBook().getId());

        if (!loan.isInProgress()){
            throw new RuntimeException("cet emprunt a deja été retourné");
        }
        loan.setReturnDate(LocalDate.now());
        loan.setInProgress(false);
        bookService.changeDisponibillity(book, true);
        loanRepository.save(loan);
    }


//    Recuperer tous les emprunts
    public List<Loan> getAllLoans(){
        return loanRepository.findAll();
    }

//    recuperer tous les emprunts d'un user
    public List<Loan> getUserLoans(long id){
        User user = userService.getUserByID(id);
        return user.getLoans();
    }
//    Recuperer un emprunt par id
    public Loan getLoanById(long id){
        return loanRepository.findById(id).orElseThrow(() -> new RuntimeException("Emprunt inexistant "));
    }



}
