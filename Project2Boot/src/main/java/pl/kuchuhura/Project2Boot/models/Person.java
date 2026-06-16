package pl.kuchuhura.Project2Boot.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name="fullname")
    @NotEmpty(message="Write the full name(Last, First, Middle)")
    @Size(min=10, max=30, message="Name should be between 10 and 30 characters")
    private String fullName;

    @Column(name="birth_year")
    @Min(value=1900, message="Birth Year should be after the year 1900")
    private int birthYear;


    @OneToMany(mappedBy = "owner", fetch =  FetchType.LAZY)
    List<Book> books;


    public Person() {

    }
    public Person(String fullName, int birthYear) {
        this.fullName = fullName;
        this.birthYear = birthYear;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}
