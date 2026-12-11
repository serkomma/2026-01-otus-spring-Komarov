package ru.otus.hw.mongock;

import com.github.cloudyrock.mongock.ChangeLog;
import com.github.cloudyrock.mongock.ChangeSet;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import ru.otus.hw.models.Author;
import ru.otus.hw.models.Book;
import ru.otus.hw.models.Comment;
import ru.otus.hw.models.Genre;
import ru.otus.hw.repositories.AuthorRepository;
import ru.otus.hw.repositories.BookRepository;
import ru.otus.hw.repositories.CommentRepository;
import ru.otus.hw.repositories.GenreRepository;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@ChangeLog
public class DatabaseChangelog {

    @ChangeSet(order = "001", id = "insertBooks", author = "skomarov")
    public void insertBooks(
            BookRepository bookRepository,
            AuthorRepository authorRepository,
            GenreRepository genreRepository,
            CommentRepository commentRepository
    ) {
        var pushkin = authorRepository.save(new Author("Pushkin"));
        var lermontov = authorRepository.save(new Author("Lermontov"));
        var comments1 = StreamSupport.stream(commentRepository.saveAll(
                List.of(
                        new Comment("Cool book!"),
                        new Comment("Fuuun!")
                )
        ).spliterator(), false).toList();
        var comments2 = StreamSupport.stream(commentRepository.saveAll(
                List.of(
                        new Comment("Mmm...nice"),
                        new Comment("Not bad")
                )
        ).spliterator(), false).toList();
        var novel = genreRepository.save(new Genre("Novel"));
        genreRepository.save(new Genre("Western"));
        bookRepository.saveAll(
                List.of(
                        new Book("Евгений Онегин", pushkin, novel, comments1),
                        new Book("Герой нашего времени", lermontov, novel, comments2)
                )
        );
    }
}
