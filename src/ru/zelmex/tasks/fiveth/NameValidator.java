package ru.zelmex.tasks.fiveth;

import ru.zelmex.tasks.exceptions.ValidateException;
import ru.zelmex.tasks.exceptions.ValidateNameException;
import ru.zelmex.tasks.exceptions.Validator;

public class NameValidator implements Validator {
    @Override
    public void validate(String value) throws ValidateException {
        if (value == null || value.isEmpty()) {
            throw new ValidateNameException("Имя не должно быть пустым");
        }
    }
}
