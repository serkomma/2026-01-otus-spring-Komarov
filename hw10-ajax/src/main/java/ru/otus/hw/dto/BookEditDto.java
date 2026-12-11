package ru.otus.hw.dto;

import lombok.NoArgsConstructor;
import ru.otus.hw.models.Book;

@NoArgsConstructor
public class BookEditDto {
    public String title;
    public String authorId;
    public String genreId;

    public BookEditDto(Book book) {
        this.title = book.getTitle();
        this.authorId = book.getAuthor().getId();
        this.genreId = book.getGenre().getId();
    }
}
