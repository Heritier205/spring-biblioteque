package com.heritier.biblioteque.Controller;

import com.heritier.biblioteque.entity.Loan;
import com.heritier.biblioteque.services.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loan")
class LoanController {
    private final LoanService loanService;

    LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    void addLoan(@RequestBody Loan loan){
        loanService.addLoan(loan);
    }

    @PatchMapping("/{id}/return")
    void returnLoan(@PathVariable long id){
        loanService.returnLoan(id);
    }

    @GetMapping
    List<Loan> getAllLoans(){
        return loanService.getAllLoans();
    }

    @GetMapping("/{id}")
    Loan getLoanById(@PathVariable long id){
        return loanService.getLoanById(id);
    }

}
