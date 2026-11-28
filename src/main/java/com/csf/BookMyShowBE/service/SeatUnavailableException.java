package com.csf.BookMyShowBE.service;

public class SeatUnavailableException extends RuntimeException{
    public SeatUnavailableException(String msg){
        super(msg);
    }
}
