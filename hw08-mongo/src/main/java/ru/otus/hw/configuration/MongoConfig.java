package ru.otus.hw.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.otus.hw.services.BookCascadeDeleteMongoEventListener;

@Configuration
public class MongoConfig {
    @Bean
    public BookCascadeDeleteMongoEventListener userCascadingMongoEventListener() {
        return new BookCascadeDeleteMongoEventListener();
    }
}
