package com.toska.rabbitmqapplication.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter @ToString
public class User {
    private Long id;
    private String firstName;
    private String lastName;
}
