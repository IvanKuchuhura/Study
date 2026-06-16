package pl.kuchuhura.Project2Boot.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name = "title")
    @NotEmpty(message = "Book title must not be empty")
    @Size(min=2, max=200, message="Book title should have size between 2 and max 200 characters")
    private String title;

    @Column(name = "author")
    @NotEmpty(message = "Book must have Author")
    @Size(min=2, max=60, message = "Author name should be between 2 and 60 characters")
    private String author;

    @Column(name="year")
    @NotNull(message="Publication year must not be empty")
    @Min(value = 1500, message = "Book must be published after the year 1500")
    private Integer year;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id" ,referencedColumnName = "id")
    private Person owner;

    @Column(name = "taken_at")
    LocalDateTime taken_at;

    @Transient
    private boolean expired;

    public Book() {

    }

    public Book(String author, String title, Integer year) {
        this.author = author;
        this.title = title;
        this.year = year;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public LocalDateTime getTaken_at() { return taken_at; }

    public void setTaken_at(LocalDateTime taken_at) { this.taken_at = taken_at; }

    public boolean isExpired() {
        return expired;
    }

    public void setExpired(boolean expired) {
        this.expired = expired;
    }
}
