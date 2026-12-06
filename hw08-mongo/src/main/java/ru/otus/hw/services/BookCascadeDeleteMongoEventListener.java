package ru.otus.hw.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.BeforeDeleteEvent;
import ru.otus.hw.exceptions.MongoCascadeDeleteException;
import ru.otus.hw.repositories.BookRepository;

import java.util.Objects;

public class BookCascadeDeleteMongoEventListener extends AbstractMongoEventListener<Object> {
    @Autowired
    private BookRepository bookRepository;

    @Override
    public void onBeforeDelete(BeforeDeleteEvent<Object> event) {
        String id = event.getSource().get("_id").toString();
        String collection = event.getCollectionName();
        switch (Objects.requireNonNull(collection)) {
            case "authors" -> {
                if (!bookRepository.findBooksByAuthor_Id(id).isEmpty()) {
                    throw new MongoCascadeDeleteException("На этого автора ещё ссылаются книги");
                }
            }
            case "genres" -> {
                if (!bookRepository.findBooksByGenre_Id(id).isEmpty()) {
                    throw new MongoCascadeDeleteException("На этого автора ещё ссылаются книги");
                }
            }
        }
    }
}
