package ru.otus.hw.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;
import ru.otus.hw.models.Genre;

import javax.annotation.Nonnull;
import java.util.Optional;

public interface GenreRepository extends CrudRepository<Genre, String> {
    @NonNull
    Optional<Genre> findById(@Nonnull String id);
}
