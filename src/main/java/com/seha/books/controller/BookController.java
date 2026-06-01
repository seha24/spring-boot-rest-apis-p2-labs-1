package com.seha.books.controller;

import com.seha.books.entity.Book;
import com.seha.books.request.BookRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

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

    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public List<Book> getBooks(@RequestParam(required = false) String category){

        return  category == null ? books : books.stream()
                                           .filter(book -> book.getCategory().equalsIgnoreCase(category))
                                           .toList();
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable @Min(value = 1) long id){
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void createBook(@Valid @RequestBody BookRequest newBookRequest){

        long id = books.isEmpty() ? 1 : books.getLast().getId() + 1;

        Book newBook = convertToBook(id, newBookRequest);

        books.add(newBook);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public void updateBook(@PathVariable @Min(value = 1) long id,
                           @Valid @RequestBody BookRequest newBookRequest)
    {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id){
                Book updatedBook = convertToBook(id, newBookRequest);
                books.set(i, updatedBook);
                return;
            }
        }
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable @Min(value = 1) long id){
        books.removeIf(book -> book.getId() == id);
    }

    private Book convertToBook(long id, BookRequest newBookRequest){

        return new Book(id, newBookRequest.getTitle(), newBookRequest.getAuthor(),
                newBookRequest.getCategory(),newBookRequest.getRating());
    }

}

