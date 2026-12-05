package ru.otus.hw.mongock;

import com.github.cloudyrock.mongock.ChangeLog;
import com.github.cloudyrock.mongock.ChangeSet;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import ru.otus.hw.models.Author;
import ru.otus.hw.models.Book;
import ru.otus.hw.models.Genre;
import ru.otus.hw.repositories.AuthorRepository;
import ru.otus.hw.repositories.BookRepository;
import ru.otus.hw.repositories.GenreRepository;

import java.util.List;

@ChangeLog
public class DatabaseChangelog {

//    @ChangeSet(order = "001", id = "dropDb", author = "skomarov", runAlways = true)
//    public void dropDb(MongoDatabase db) {
//        db.drop();
//    }
//
//    @ChangeSet(order = "002", id = "insertAuthors", author = "skomarov")
//    public void insertLermontov(MongoDatabase db) {
//        MongoCollection<Document> myCollection = db.getCollection("authors");
//        var doc = new Document().append("fullName", "Lermontov");
//        myCollection.insertOne(doc);
//    }
//
//    @ChangeSet(order = "003", id = "insertPushkin", author = "skomarov")
//    public void insertPushkin(AuthorRepository repository) {
//        repository.save(new Author("Pushkin"));
//    }
//
//    @ChangeSet(order = "004", id = "insertGenres", author = "skomarov")
//    public void insertGenres(GenreRepository repository) {
//        repository.saveAll(List.of(new Genre("Novel"), new Genre("Western")));
//    }
//
//    @ChangeSet(order = "004", id = "insertGenres", author = "skomarov")
//    public void insertGenres(BookRepository repository) {
//        repository.saveAll(List.of(new Book()));
//    }

    @ChangeSet(order = "001", id = "insertBooks", author = "skomarov")
    public void insertBooks(
            BookRepository bookRepository,
            AuthorRepository authorRepository,
            GenreRepository genreRepository
    ) {
        var pushkin = authorRepository.save(new Author("Pushkin"));
        var lermontov = authorRepository.save(new Author("Lermontov"));
        var novel = genreRepository.save(new Genre("Novel"));
        genreRepository.save(new Genre("Western"));
        bookRepository.saveAll(
                List.of(
                        new Book("Евгений Онегин", pushkin, novel),
                        new Book("Герой нашего времени", lermontov, novel)
                )
        );
    }
}
