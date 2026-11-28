package com.csf.BookMyShowBE.dto;

import com.csf.BookMyShowBE.entity.Customer;

public record ProfileResponse(Long id, String name, String email, String phone) {
    public static  ProfileResponse from(Customer customer){
        return  new ProfileResponse(customer.getId(), customer.getName(), customer.getEmail(), customer.getPhone());
    }
}
