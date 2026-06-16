package pl.kuchuhura.Project2Boot.controllers;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import pl.kuchuhura.Project2Boot.models.Book;
import pl.kuchuhura.Project2Boot.services.BookService;
import pl.kuchuhura.Project2Boot.services.PersonService;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final PersonService personService;

    //private final BookValidator bookValidator;
    public BookController(BookService bookService, PersonService personService) {
        this.bookService = bookService;
        this.personService = personService;
    }

    @GetMapping("")
    public String index(Model model, @RequestParam(value = "page", required = false) Integer page,
                                    @RequestParam(value = "size", required = false) Integer size,
                                    @RequestParam(value = "sortByYear", required = false) boolean sortByYear) {
        if(page == null || size == null)
            model.addAttribute("books", bookService.findAll(sortByYear));
        else {
            model.addAttribute("books", bookService.findWithPagination(page, size, sortByYear));
        }
        return "books/index-book";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("book",  bookService.findOne(id).get());

        model.addAttribute("owner", bookService.getPersonBooks(id));

        model.addAttribute("people", personService.findAll());
        return "books/show-book";
    }

    @GetMapping("/new-book")
    public String newBook(@ModelAttribute("book") Book book) {
        return "books/new-book";
    }

    @PostMapping
    public String create(@ModelAttribute("book") @Valid Book book, BindingResult result) {
        if (result.hasErrors()) {
            return "books/new-book";
        }
        bookService.save(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}/edit-book")
    public String edit(@PathVariable("id") int id, Model model) {
        model.addAttribute("book",  bookService.findOne(id).get());
        return "books/edit-book";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("book") @Valid Book book, BindingResult result,@PathVariable("id") int id) {
        if (result.hasErrors()) {
            return "books/edit-book";
        }
        bookService.update(id,book);
        return "redirect:/books";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        bookService.delete(id);
        return "redirect:/books";
    }

    @PatchMapping("/{id}/release")
    public String release(@PathVariable("id") int id) {
        bookService.release(id);

        return "redirect:/books/" + id;
    }

    @PatchMapping("/{id}/assign")
    public String assign(@PathVariable("id") int id,
                         @RequestParam("personId") int personId) {
        bookService.assign(id, personId);
        return "redirect:/books/" + id;
    }

    @GetMapping("/search")
    public String searchPage() {
        return "books/search";
    }

    @GetMapping("/search/result")
    public String search(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        model.addAttribute("books", bookService.findByTitleStartingWith(keyword));
        return "books/search";
    }

}
