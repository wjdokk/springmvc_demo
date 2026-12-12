package org.example.exception;

public class DeptHasStudentException extends RuntimeException{
    public DeptHasStudentException(String msg){
        super(msg);
    }
}
