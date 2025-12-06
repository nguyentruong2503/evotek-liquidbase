package com.example.liquidbase.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class UserDTO {
    private Long id;
    private String name;
    private Date dob;
    private String gender;
    private String email;
    private String phoneNumber;
}
