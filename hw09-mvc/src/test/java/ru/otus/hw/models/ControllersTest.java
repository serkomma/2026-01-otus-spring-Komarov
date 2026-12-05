package ru.otus.hw.models;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.otus.hw.controller.AuthorsController;
import ru.otus.hw.controller.BookController;
import ru.otus.hw.controller.GenresController;
import ru.otus.hw.repositories.AuthorRepository;
import ru.otus.hw.repositories.BookRepository;
import ru.otus.hw.repositories.CommentRepository;
import ru.otus.hw.repositories.GenreRepository;
import ru.otus.hw.services.AuthorService;
import ru.otus.hw.services.BookService;
import ru.otus.hw.services.GenreService;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(controllers = { AuthorsController.class, GenresController.class, BookController.class })
@TestPropertySource(properties = "mongock.enabled=false")
public class ControllersTest {
    @Autowired
    MockMvc mvc;
    @MockitoBean
    BookService bookService;
    @MockitoBean
    BookRepository bookRepository;
    @MockitoBean
    AuthorService authorService;
    @MockitoBean
    AuthorRepository authorRepository;
    @MockitoBean
    GenreService genreService;
    @MockitoBean
    GenreRepository genreRepository;
    @MockitoBean
    CommentRepository commentRepository;

    List<Author> authors = List.of(new Author("author_1"));

    List<Genre> genres = List.of(
            new Genre("genre_1"),
            new Genre("genre_2")
    );

    @AfterEach
    void tearDown() {
        bookRepository.deleteAll();
    }

    @Test
    void authorsTest() throws Exception {
        when(authorService.findAll()).thenReturn(authors);
        mvc.perform(get("/authors"))
                .andExpect(view().name("authors"))
                .andExpect(model().attribute("authors", authors));
    }

    @Test
    void genresTest() throws Exception {
        when(genreService.findAll()).thenReturn(genres);
        mvc.perform(get("/genres"))
                .andExpect(view().name("genres"))
                .andExpect(model().attribute("genres", genres));
    }

    @Test
    void booksListTest() throws Exception {
        var books = List.of(new Book("title", authors.get(0), genres.get(0)));
        when(bookService.findAll()).thenReturn(books);
        mvc.perform(get("/"))
                .andExpect(view().name("books"))
                .andExpect(model().attribute("books", books));
    }

    @Test
    void booksEditTest() throws Exception {
        var book = new Book("title", authors.get(0), genres.get(0));
        when(bookService.findById("1")).thenReturn(Optional.of(book));
        when(authorService.findAll()).thenReturn(authors);
        when(genreService.findAll()).thenReturn(genres);
        mvc.perform(get("/edit").param("id", "1"))
                .andExpect(view().name("edit_book"))
                .andExpect(model().attribute("book", book))
                .andExpect(model().attribute("authors", authors))
                .andExpect(model().attribute("genres", genres));
    }
}
