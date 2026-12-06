package ru.otus.hw.models;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.context.annotation.Import;
import ru.otus.hw.configuration.MongoConfig;
import ru.otus.hw.exceptions.MongoCascadeDeleteException;
import ru.otus.hw.repositories.AuthorRepository;
import ru.otus.hw.repositories.BookRepository;
import ru.otus.hw.repositories.GenreRepository;

import static org.junit.jupiter.api.Assertions.assertThrows;

@DataMongoTest
@Import(MongoConfig.class)
public class MongoTest {
    @Autowired
    BookRepository bookRepository;
    @Autowired
    AuthorRepository authorRepository;
    @Autowired
    GenreRepository genreRepository;

    @AfterEach
    void tearDown() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        genreRepository.deleteAll();
    }

    @Test
    void shouldThrowAfterCascadeDelete() {
        Author author = authorRepository.save(new Author("author_1"));
        Genre genre = genreRepository.save(new Genre("genre_1"));
        bookRepository.save(new Book("title_1", author, genre));

        assertThrows(
                MongoCascadeDeleteException.class,
                () -> authorRepository.delete(author)
        );
    }
}
