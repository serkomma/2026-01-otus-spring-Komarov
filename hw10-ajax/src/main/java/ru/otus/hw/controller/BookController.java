package ru.otus.hw.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.otus.hw.dto.BookEditDto;
import ru.otus.hw.models.Book;
import ru.otus.hw.services.AuthorService;
import ru.otus.hw.services.BookService;
import ru.otus.hw.services.GenreService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;
    private final GenreService genreService;

    @GetMapping("/api/book")
    public List<Book> allBooks() {
        return bookService.findAll();
    }

    @GetMapping("api/book/{id}")
    public Book getBook(@PathVariable String id) {
        return bookService.findById(id).orElseThrow();
    }

    @PostMapping("api/book/{id}")
    public Book editBook(@PathVariable String id, @RequestBody BookEditDto bookEditDto) {
        return bookService.update(id, bookEditDto.title, bookEditDto.authorId, bookEditDto.genreId);
    }

    @DeleteMapping("api/book/{id}")
    public void deleteBook(@PathVariable String id) {
        bookService.deleteById(id);
    }
}
