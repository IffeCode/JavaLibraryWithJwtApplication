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

import static java.util.stream.Collectors.toList;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    //Hämtar en specifik bok baserat på id och returnerar HATEOAS-länkar
    @GetMapping("/")
    public CollectionModel<EntityModel<Book>> findAll() {

        //Hämtar alla böcker från databasen via BookService
        var books = bookService.findAll().stream()

                /*
                Gör varje bok till en EntityModel och lägger till länk som
                leder till den specifika bokens information
                 */
                .map(book -> EntityModel.of(book,
                        linkTo(methodOn(BookController.class)
                                .findById(book.getId())).withSelfRel()))

                //Samlar alla böcker med deras länkar i en lista
                .toList();

                /*
                Returnerar hela boklistan som en CollectionModel
                och lägger till en länk tillbaka till boklistan
                 */
        return CollectionModel.of(books,
                linkTo(methodOn(BookController.class).findAll()).withSelfRel());
    }

    //Hämtar en specifik bok baserat på id och returnerar HATEOAS-länkar
    @GetMapping("/{id}")
    public EntityModel<Book> findById(@PathVariable Long id) {

        Book book = bookService.findById(id);

        /*
        Returnerar boken tillsammans med två länkar
        self - länk till den aktuella boken
        books - länk tillbaka till alla böcker
         */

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
