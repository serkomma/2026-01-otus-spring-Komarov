package ru.otus.hw.models;

import com.fasterxml.jackson.databind.ObjectMapper;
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
import ru.otus.hw.dto.BookEditDto;
import ru.otus.hw.repositories.AuthorRepository;
import ru.otus.hw.repositories.BookRepository;
import ru.otus.hw.repositories.CommentRepository;
import ru.otus.hw.repositories.GenreRepository;
import ru.otus.hw.services.AuthorService;
import ru.otus.hw.services.BookService;
import ru.otus.hw.services.GenreService;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = { AuthorsController.class, GenresController.class, BookController.class })
@TestPropertySource(properties = "mongock.enabled=false")
public class ControllersTest {
    @Autowired
    MockMvc mvc;
    @Autowired
    private ObjectMapper mapper;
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

    List<Author> authors = List.of(new Author("1", "author_1"));

    List<Genre> genres = List.of(
            new Genre("1", "genre_1"),
            new Genre("2", "genre_2")
    );

    @AfterEach
    void tearDown() {
        bookRepository.deleteAll();
    }

    @Test
    void authorsTest() throws Exception {
        when(authorService.findAll()).thenReturn(authors);
        mvc.perform(get("/api/authors"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(authors)));
    }

    @Test
    void genresTest() throws Exception {
        when(genreService.findAll()).thenReturn(genres);
        mvc.perform(get("/api/genres"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(genres)));
    }

    @Test
    void booksListTest() throws Exception {
        var books = List.of(new Book("title", authors.get(0), genres.get(0)));
        when(bookService.findAll()).thenReturn(books);
        mvc.perform(get("/api/book"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(books)));
    }

    @Test
    void booksEditTest() throws Exception {
        var book = new Book("title", authors.get(0), genres.get(0));
        when(bookService.findById("1")).thenReturn(Optional.of(book));
        when(authorService.findAll()).thenReturn(authors);
        when(genreService.findAll()).thenReturn(genres);
        when(bookService.update(any(), any(), any(), any())).thenReturn(book);
        mvc.perform(post("/api/book/1").contentType(APPLICATION_JSON).content(mapper.writeValueAsString(new BookEditDto(book))))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(book)));
    }
}
