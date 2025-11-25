package ru.zelmex.tasks.first;

import java.net.URI;

public class firstTask {
    public static void first(){
        System.out.println(parseStringToURI("https://ya.ru"));
        System.out.println(parseStringToURI("\\\\"));
        System.out.println(parseStringToURI(null));
    }
    public static URI parseStringToURI(final String input) {
        try{
            return new URI(input);
        }
        catch (Throwable throwable){
            return null;
        }
    }
}
