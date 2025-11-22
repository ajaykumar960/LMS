package com.LMS.Lib.Management.Syetem.service;

import com.LMS.Lib.Management.Syetem.model.Book;
import com.LMS.Lib.Management.Syetem.model.Loan;
import com.LMS.Lib.Management.Syetem.model.Member;
import com.LMS.Lib.Management.Syetem.repository.BookRepository;
import com.LMS.Lib.Management.Syetem.repository.LoanRepository;
import com.LMS.Lib.Management.Syetem.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;

    public LoanService(LoanRepository loanRepo, BookRepository bookRepo, MemberRepository memberRepo) {
        this.loanRepo = loanRepo;
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
    }

    public List<Loan> findActiveLoans() { return loanRepo.findByReturnedFalse(); }

    public Optional<Loan> findById(Long id) { return loanRepo.findById(id); }

    public Loan checkout(Long bookId, Long memberId) {
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));
        if (!book.isAvailable()) throw new RuntimeException("Book not available");
        Member member = memberRepo.findById(memberId).orElseThrow(() -> new RuntimeException("Member not found"));
        book.setAvailable(false);
        bookRepo.save(book);
        Loan loan = new Loan(book, member);
        loan.setLoanDate(LocalDateTime.now());
        return loanRepo.save(loan);
    }

    public Loan returnBook(Long loanId) {
        Loan loan = loanRepo.findById(loanId).orElseThrow(() -> new RuntimeException("Loan not found"));
        if (loan.isReturned()) throw new RuntimeException("Already returned");
        loan.setReturned(true);
        loan.setReturnDate(LocalDateTime.now());
        Book book = loan.getBook();
        book.setAvailable(true);
        bookRepo.save(book);
        return loanRepo.save(loan);
    }
}
