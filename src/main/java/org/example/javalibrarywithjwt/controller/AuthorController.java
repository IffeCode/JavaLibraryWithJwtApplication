package org.example.javalibrarywithjwt.controller;

import jakarta.validation.Valid;
import org.example.javalibrarywithjwt.model.Author;
import org.example.javalibrarywithjwt.service.AuthorService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    //Listar alla författare mew HATEOAS-länkar
    @GetMapping("/")
    public CollectionModel<EntityModel<Author>> findAll() {

        //Hämtar alla författare från databasen
        var authors =  authorService.findAll().stream()


                /*
                Gör varje författare till en EntityModel och lägger till en länk
                som leder till den specifika författarens information
                 */
                .map(author -> EntityModel.of(author,
                        linkTo(methodOn(AuthorController.class)
                                .findById(author.getId())).withSelfRel()))
                // Samlar alla författare med deras länkar i en lista
                .toList();

                /*
                 Returnerar hela författarlistan som en CollectionModel
                 och lägger till en länk tillbaka till författarlistan
                 */
        return CollectionModel.of(authors,
                linkTo(methodOn(AuthorController.class).findAll()).withSelfRel());


    }

    // Hämtar en specifik författare baserat på ID och returnerar HATEOAS-länkar
    @GetMapping("/{id}")
    public EntityModel <Author> findById(@PathVariable Long id) {

        // Hämtar författaren med det angivna ID:t från AuthorService
        Author author = authorService.findById(id);

        /*
         Returnerar författaren tillsammans med två länkar:
         self - länk till den aktuella författaren
         authors - länk tillbaka till alla författare
         */
        return EntityModel.of(author,
                linkTo(methodOn(AuthorController.class).findById(id)).withSelfRel(),
                linkTo(methodOn(AuthorController.class).findAll()).withRel("authors"));


    }

    /*
    ResponseEntity istället för public Author create -
    får 201 created istället för 200 ok,
    tydligare med 201!
     */
    @PostMapping
    public ResponseEntity<Author> create(
            @Valid @RequestBody Author author) {
        Author createdAuthor = authorService.create(author);

        return ResponseEntity.status(
                HttpStatus.CREATED)
                .body(createdAuthor);
    }

    //uppdaterar författare
    @PutMapping("/{id}")
    public Author update(@PathVariable Long id,
                         @Valid @RequestBody Author updatedAuthor) {
        return authorService.updateAuthor(id, updatedAuthor);
    }

    /*
    Ger 204 no content istället för 200 ok,
    tydligare context för användaren om vad som skett!
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        authorService.deleteAuthor(id);

        return ResponseEntity.noContent().build();
    }

}
