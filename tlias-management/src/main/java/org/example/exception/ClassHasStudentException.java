package org.example.exception;

public class ClassHasStudentException extends RuntimeException{
    public ClassHasStudentException(String msg){
        super(msg);
    }
}