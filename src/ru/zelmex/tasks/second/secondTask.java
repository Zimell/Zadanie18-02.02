package ru.zelmex.tasks.second;

import ru.zelmex.tasks.exceptions.UserInputException;

public class secondTask {
    public static void second(){
        final UserInputException userInputException = new UserInputException("Ошибка ввода!");
        System.out.println(userInputException.getMessage());
    }
}
