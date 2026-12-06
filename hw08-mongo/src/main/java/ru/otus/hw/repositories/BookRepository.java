package ru.otus.hw.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;
import ru.otus.hw.models.Book;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends CrudRepository<Book, String> {

    @Override
    @NonNull
    List<Book> findAll();

    @Override
    @NonNull
    Optional<Book> findById(@Nonnull String id);

    List<Book> findBooksByAuthor_Id(String authorId);

    List<Book> findBooksByGenre_Id(String genreId);

    void deleteById(@Nonnull String id);
}
