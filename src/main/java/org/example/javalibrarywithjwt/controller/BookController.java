package org.example.javalibrarywithjwt.controller;

import jakarta.validation.Valid;
import org.example.javalibrarywithjwt.model.Book;
import org.example.javalibrarywithjwt.repository.BookRepository;
import org.example.javalibrarywithjwt.service.BookService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.swing.text.html.parser.Entity;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    //Hämtar alla böcker
    @GetMapping("/")
    public CollectionModel<EntityModel<Book>> findAll() {

        var books = bookService.findAll().stream()
                .map(book -> EntityModel.of(book))
                .toList();

        return CollectionModel.of(books);
    }

    //Hämtar en specifik bok baserat på id
    @GetMapping("/{id}")
    public EntityModel<Book> findById(@PathVariable Long id) {

        Book book = bookService.findById(id);

        return EntityModel.of(book,
                linkTo(methodOn(BookController.class).findById(id)).withSelfRel(),
                linkTo(methodOn(BookController.class).findAll()).withRel("books"));

    }

    //Skapar en bok
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@Valid @RequestBody Book book) {
        return bookService.create(book);
    }

    //Uppdaterar en bok
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id,
                       @Valid @RequestBody Book book) {
        return bookService.update(id, book);
    }
    //Raderar en bok
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        bookService.deleteById(id);
    }

}
