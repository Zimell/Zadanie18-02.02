package ru.zelmex.tasks.exceptions;

public class UserInputException extends Exception{
    public UserInputException(){
        super();
    }

    public UserInputException(String message){
        super(message);
    }

}
