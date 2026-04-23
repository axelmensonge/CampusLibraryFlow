package com.example.library.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "loans")
public class Loan {

    public enum LoanStatus {
        ACTIVE,
        RETURNED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long bookId;

    @Column(nullable = false)
    private String studentEmail;

    @Column(nullable = false)
    private LocalDate dueDate;

    @Column(nullable = false)
    private LoanStatus status;

    @Column(nullable = false)
    private LocalDate createdAt;

    @Column
    private LocalDate returnedAt;

    public Loan(Long bookId, String studentEmail, LocalDate dueDate, LoanStatus status, LocalDate createdAt) {
        this.bookId = bookId;
        this.studentEmail = studentEmail;
        this.dueDate = dueDate;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static Loan create(Long bookId, String studentEmail, LocalDate dueDate) {
        return new Loan(bookId, studentEmail, dueDate, LoanStatus.ACTIVE, LocalDate.now());
    }

    public void markAsReturned() {
        if (status == LoanStatus.RETURNED) {
            throw new BusinessException("Le prêt a déjà été retourné");
        }
        this.status = LoanStatus.RETURNED;
        this.returnedAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(LocalDate returnedAt) {
        this.returnedAt = returnedAt;
    }
}
