package ru.otus.hw.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.otus.hw.models.Author;

import javax.annotation.Nonnull;
import java.util.Optional;

public interface AuthorRepository extends CrudRepository<Author, String> {
    @Nonnull
    Optional<Author> findById(@Nonnull String id);
}
