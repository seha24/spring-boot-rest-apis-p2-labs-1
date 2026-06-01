package com.seha.books.controller;

import com.seha.books.entity.Book;
import com.seha.books.exception.BookErrorResponse;
import com.seha.books.exception.BookNotFoundException;
import com.seha.books.request.BookRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@Tag(name = "Books Rest API endpoints", description = "operation related to Books")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private List<Book> books = new ArrayList<>();

    public BookController() {
        initialiseBooks();
    }

    private void initialiseBooks(){
        books.addAll(List.of(
                new Book(1, "java bootcamp","Edward Newgate","computer Science",5),
                new Book(2, "spring boot 4","Marshall teach","computer Science",5),
                new Book(3, "calculus","William Kidd","Math",5),
                new Book(4, "how earth works","Thomas Cavendish","science",2),
                new Book(5, "a pirate's treasure ","Henry Avery","history",3),
                new Book(6, "algebra","John Doe","Math",1)
        ));
    }

    @Operation(summary = "Get all books", description = "retrieve all available books")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public List<Book> getBooks(@Parameter(description = "optional query parameter")
                                   @RequestParam(required = false) String category){

        return  category == null ? books : books.stream()
                                           .filter(book -> book.getCategory().equalsIgnoreCase(category))
                                           .toList();
    }

    @Operation(summary = "Get a book by id", description = "retrieve a specific book by id")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public Book getBookById(@Parameter(description = "id of the book must be retrieved")
                                @PathVariable @Min(value = 1) long id){
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(()-> new BookNotFoundException("Book not found! - " + id));
    }

    @Operation(summary = "Create a new book", description = "add a new book")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void createBook(@Valid @RequestBody BookRequest newBookRequest){

        long id = books.isEmpty() ? 1 : books.getLast().getId() + 1;

        Book newBook = convertToBook(id, newBookRequest);

        books.add(newBook);
    }

    @Operation(summary = "Update a book by id", description = "update the details of an existing book")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public Book updateBook(@Parameter(description = "id of the book to update must be retrieved")
                               @PathVariable @Min(value = 1) long id,
                           @Valid @RequestBody BookRequest newBookRequest)
    {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id){
                Book updatedBook = convertToBook(id, newBookRequest);
                books.set(i, updatedBook);
                return updatedBook;
            }
        }

        throw new BookNotFoundException("Book not found! - " + id);
    }

    @Operation(summary = "Delete a book by id", description = "remove a book")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBook(@Parameter(description = "id of the book to delete must be retrieved")
                               @PathVariable @Min(value = 1) long id)
    {
        books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(()-> new BookNotFoundException("Book not found! - " + id));

        books.removeIf(book -> book.getId() == id);
    }

    private Book convertToBook(long id, BookRequest newBookRequest){

        return new Book(id, newBookRequest.getTitle(), newBookRequest.getAuthor(),
                newBookRequest.getCategory(),newBookRequest.getRating());
    }


    @ExceptionHandler
    public ResponseEntity<BookErrorResponse> handleException(BookNotFoundException e){
        BookErrorResponse bookErrorResponse1 = new BookErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(bookErrorResponse1,HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler
    public ResponseEntity<BookErrorResponse> handleException(Exception e){
        BookErrorResponse bookErrorResponse1 = new BookErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                //e.getMessage(),
                "invalid request!",
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(bookErrorResponse1,HttpStatus.BAD_REQUEST);
    }

}

