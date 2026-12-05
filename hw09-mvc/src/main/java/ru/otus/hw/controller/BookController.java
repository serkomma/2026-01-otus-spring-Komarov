package ru.otus.hw.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.otus.hw.models.Book;
import ru.otus.hw.services.AuthorService;
import ru.otus.hw.services.BookService;
import ru.otus.hw.services.GenreService;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;
    private final GenreService genreService;

    @GetMapping("/")
    public String booksPage(Model model) {
        var books = bookService.findAll();
        model.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/show")
    public String showPage(@RequestParam("id") String id, Model model) {
        var book = bookService.findById(id).orElseThrow();
        model.addAttribute("book", book);
        return "book";
    }

    @GetMapping("/edit")
    public String editPage(@RequestParam("id") String id, Model model) {
        var book = bookService.findById(id).orElseThrow();
        var authors = authorService.findAll();
        var genres = genreService.findAll();
        model.addAttribute("book", book);
        model.addAttribute("authors", authors);
        model.addAttribute("genres", genres);
        return "edit_book";
    }

    @PostMapping("/edit")
    public String saveBook(
            String id,
            @RequestParam("nameInput") String title,
            @RequestParam("authorInput") String authorId,
            @RequestParam("genreInput") String genreId
    ) {
        bookService.update(id, title, authorId, genreId);
        return "redirect:/";
    }

    @PostMapping("/delete")
    public String delete(String id) {
        bookService.deleteById(id);
        return "redirect:/";
    }
}
