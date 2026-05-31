package com.seha.books.controller;

import com.seha.books.entity.Book;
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

    @GetMapping()
    public List<Book> getBooks(@RequestParam(required = false) String category){

        return  category == null ? books : books.stream()
                                           .filter(book -> book.getCategory().equalsIgnoreCase(category))
                                           .toList();
    }


    @GetMapping("/{title}")
    public Book getBookByTitle(@PathVariable String title){
        return books.stream()
                .filter(book -> book.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public void createBook(@RequestBody Book newBook){

        boolean isBookNotMatched = books.stream()
                                        .noneMatch(book -> book.getTitle().equalsIgnoreCase(newBook.getTitle()));

        if (isBookNotMatched){
            books.add(newBook);
        }

        //System.out.println(books);
    }

    @PutMapping("/{title}")
    public void updateBook(@PathVariable String title, @RequestBody Book updatedBook){

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(title)){
                books.set(i, updatedBook);
                return;
            }
        }
    }

    @DeleteMapping("/{title}")
    public void updateBook(@PathVariable String title){
        books.removeIf(book -> book.getTitle().equalsIgnoreCase(title));
    }

}

