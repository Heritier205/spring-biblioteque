package com.heritier.biblioteque.repository;

import com.heritier.biblioteque.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    Loan findByBook_Id(Long bookId);
    Loan findByUser_Id(Long userId);

}
