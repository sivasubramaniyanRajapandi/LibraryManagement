package org.example.LibraryManagement;

public class BookNotFoundException extends Exception{
    public BookNotFoundException(String message){
        super(message);
    }

}
