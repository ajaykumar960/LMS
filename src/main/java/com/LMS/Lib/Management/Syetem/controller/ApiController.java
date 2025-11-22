package com.LMS.Lib.Management.Syetem.controller;

import com.LMS.Lib.Management.Syetem.model.Book;
import com.LMS.Lib.Management.Syetem.model.Loan;
import com.LMS.Lib.Management.Syetem.model.Member;
import com.LMS.Lib.Management.Syetem.repository.BookRepository;
import com.LMS.Lib.Management.Syetem.repository.MemberRepository;
import com.LMS.Lib.Management.Syetem.service.BookService;
import com.LMS.Lib.Management.Syetem.service.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final BookService bookService;
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final LoanService loanService;

    public ApiController(BookService bookService, BookRepository bookRepo, MemberRepository memberRepo, LoanService loanService) {
        this.bookService = bookService;
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
        this.loanService = loanService;
    }

    // Books
    @GetMapping("/books")
    public List<Book> listBooks(@RequestParam(required = false) String q) {
        if (q == null || q.isEmpty()) return bookService.findAll();
        return bookService.search(q);
    }

    @PostMapping("/books")
    public Book createBook(@RequestBody Book book) { return bookService.save(book); }

    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book b) {
        return bookService.findById(id).map(book -> {
            book.setTitle(b.getTitle());
            book.setAuthor(b.getAuthor());
            book.setIsbn(b.getIsbn());
            book.setAvailable(b.isAvailable());
            return ResponseEntity.ok(bookService.save(book));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Members
    @GetMapping("/members")
    public List<Member> listMembers() { return memberRepo.findAll(); }

    @PostMapping("/members")
    public Member createMember(@RequestBody Member m) { return memberRepo.save(m); }

    // Loans
    @GetMapping("/loans")
    public List<Loan> listLoans() { return loanService.findActiveLoans(); }

    @PostMapping("/loans/checkout")
    public ResponseEntity<?> checkout(@RequestParam Long bookId, @RequestParam Long memberId) {
        try {
            Loan loan = loanService.checkout(bookId, memberId);
            return ResponseEntity.ok(loan);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PutMapping("/loans/{id}/return")
    public ResponseEntity<?> returnLoan(@PathVariable Long id) {
        try {
            Loan loan = loanService.returnBook(id);
            return ResponseEntity.ok(loan);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
