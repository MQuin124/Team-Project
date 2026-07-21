package com.book_database.book_database;

import jakarta.persistence.*;

@Entity
public class Book {
    @Id
    private String isbn; // Using ISBN as the unique Book ID

    private String name;
    private String description;
    private double price;
    private String genre;
    private String publisher;
    private int yearPublished;
    private int copiesSold;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    // Getters and Setters (or use Lombok @Data)
    public String getIsbn()
    { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public int getYearPublished() { return yearPublished; }
    public void setYearPublished(int yearPublished) { this.yearPublished = yearPublished; }
    public int getCopiesSold() { return copiesSold; }
    public void setCopiesSold(int copiesSold) { this.copiesSold = copiesSold; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}