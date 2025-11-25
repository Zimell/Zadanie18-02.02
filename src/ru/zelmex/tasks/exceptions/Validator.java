package ru.zelmex.tasks.exceptions;

public interface Validator {
    void validate(String value) throws ValidateException;
}
