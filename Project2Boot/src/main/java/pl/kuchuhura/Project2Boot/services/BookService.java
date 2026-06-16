package pl.kuchuhura.Project2Boot.services;

import jakarta.transaction.Transactional;
import org.hibernate.Hibernate;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import pl.kuchuhura.Project2Boot.models.Book;
import pl.kuchuhura.Project2Boot.models.Person;
import pl.kuchuhura.Project2Boot.repositories.BooksRepository;


import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BooksRepository booksRepository;
    private final PersonService personService;

    public BookService(BooksRepository booksRepository, PersonService personService) {
        this.booksRepository = booksRepository;
        this.personService = personService;
    }

    public List<Book> findAll(boolean sortByYear) {
        if (sortByYear) {
            return booksRepository.findAll(Sort.by("year"));
        } else {
            return booksRepository.findAll();
        }
    }

    public List<Book> findWithPagination(Integer page, Integer size, boolean sortByYear) {
        if(page != null && size != null)
            return booksRepository.findAll(PageRequest.of(page, size, Sort.by("year"))).getContent();
         else
            return booksRepository.findAll(PageRequest.of(page, size)).getContent();
    }

    public Optional<Book> findOne(int id) {
        return  booksRepository.findById(id);
    }

    public Person getPersonBooks(int bookId) {
        return booksRepository.findById(bookId)
                .map(Book :: getOwner)
                .orElse(null);
    }

    @Transactional
    public Book save(Book book) {
        return booksRepository.save(book);
    }

    @Transactional
    public void update(int id, Book updatedBook) {
        Optional<Book> book = findOne(id);
        Book toUpdate = book.get();
        toUpdate.setTitle(updatedBook.getTitle());
        toUpdate.setAuthor(updatedBook.getAuthor());
        toUpdate.setYear(updatedBook.getYear());
    }

    @Transactional
    public void release(int id) {
        Optional<Book> book = findOne(id);
        Book toRelease = book.get();
        toRelease.setOwner(null);
        booksRepository.save(toRelease);
    }

    @Transactional
    public void assign(int id, int personId) {
        Optional<Book> book = findOne(id);
        Optional<Person> person = personService.findOne(personId);

        if(book.isPresent() && person.isPresent()) {
            Book toAssignBook = book.get();
            Person toAssignPerson = person.get();

            toAssignBook.setOwner(toAssignPerson);
            toAssignPerson.getBooks().add(toAssignBook);

            booksRepository.save(toAssignBook);
        }

    }

    @Transactional
    public void delete(int id) {
        booksRepository.deleteById(id);
    }

    public List<Book> findByTitleStartingWith(String title) {
        List<Book> books = booksRepository.findByTitleStartingWith(title);

        for(Book book : books) {
            if(book.getOwner() != null) {
                Hibernate.initialize(book.getOwner());
            }
        }
        return books;
    }
}
