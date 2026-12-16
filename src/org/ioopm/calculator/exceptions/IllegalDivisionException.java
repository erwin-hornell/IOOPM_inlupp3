package org.ioopm.calculator.exceptions;

public class IllegalDivisionException extends RuntimeException{
    public IllegalDivisionException(){
        super();
    }
    public IllegalDivisionException(String msg){
        super(msg);
    }
}