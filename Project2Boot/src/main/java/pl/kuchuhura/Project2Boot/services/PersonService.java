package pl.kuchuhura.Project2Boot.services;

import jakarta.transaction.Transactional;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import pl.kuchuhura.Project2Boot.models.Book;
import pl.kuchuhura.Project2Boot.models.Person;
import pl.kuchuhura.Project2Boot.repositories.BooksRepository;
import pl.kuchuhura.Project2Boot.repositories.PersonRepository;


import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    private final PersonRepository personRepository;
    private final BooksRepository booksRepository;

    public PersonService(PersonRepository personRepository, BooksRepository booksRepository) {
        this.personRepository = personRepository;
        this.booksRepository = booksRepository;
    }

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Optional<Person> findOne(int id) {
        return personRepository.findById(id);
    }

    public List<Book> findAllBooks(int id) {
        Optional<Person> person = findOne(id);

        if(person.isPresent()) {
            List<Book> books = person.get().getBooks();
            Hibernate.initialize(books);

            LocalDateTime now =  LocalDateTime.now();

            for(Book book : books) {
                if (book.getTaken_at() != null) {
                    long daysPassed = ChronoUnit.DAYS.between(book.getTaken_at(), now);
                    book.setExpired(daysPassed > 10);
                } else {
                    book.setExpired(false);
                }
            }
            return books;
        } else {
            return Collections.emptyList();
        }
    }

    @Transactional
    public Person save(Person person) {
        return personRepository.save(person);
    }

    @Transactional
    public void delete(int id) {
        personRepository.deleteById(id);
    }

    @Transactional
    public void update(int id, Person updatedPerson) {
        Optional<Person> person = findOne(id);
        if(person.isPresent()) {
            Person toUpdate = person.get();
            toUpdate.setFullName(updatedPerson.getFullName());
            toUpdate.setBirthYear(updatedPerson.getBirthYear());
            personRepository.save(toUpdate);
        }
    }


}
