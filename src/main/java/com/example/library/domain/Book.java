package com.example.library.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private int stock;

    public Book(String title, String author, int stock) {
        if (stock < 0) {
            throw new BusinessException("Le stock ne peut pas être négatif");
        }
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    public static Book create(String title, String author, int stock) {
        return new Book(title, author, stock);
    }

    public void decrementStock() {
        if (stock <= 0) {
            throw new BusinessException("Livre indisponible");
        }
        stock--;
    }

    public void incrementStock() {
        stock++;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
