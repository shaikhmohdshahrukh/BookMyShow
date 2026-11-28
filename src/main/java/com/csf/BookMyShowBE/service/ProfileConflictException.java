package com.csf.BookMyShowBE.service;

public class ProfileConflictException extends RuntimeException{
    public ProfileConflictException(String msg){
        super(msg);
    }
}
