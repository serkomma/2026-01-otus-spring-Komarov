package ru.otus.hw.exceptions;

public class MongoCascadeDeleteException extends RuntimeException {
    public MongoCascadeDeleteException(String message) {
        super(message);
    }
}
