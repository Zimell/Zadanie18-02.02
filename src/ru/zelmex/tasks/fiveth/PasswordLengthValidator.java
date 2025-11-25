package ru.zelmex.tasks.fiveth;

import ru.zelmex.tasks.exceptions.ValidateException;
import ru.zelmex.tasks.exceptions.ValidatePasswordException;
import ru.zelmex.tasks.exceptions.Validator;

public class PasswordLengthValidator implements Validator {
    private final int minLength;

    public PasswordLengthValidator(final int minLength) {
        this.minLength = minLength;
    }

    @Override
    public void validate(final String password) throws ValidateException {
        if (password == null || password.length() < minLength) {
            throw new ValidatePasswordException(
                String.format("Пароль должен быть больше %d символов", minLength)
            );
        }
    }
}
