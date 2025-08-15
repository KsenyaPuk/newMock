package com.example.newMock1211.Model;

import lombok.Data;

import java.util.List;

@Data
public class ResponseDTO {

    private String id;
    private String guid;
    private int balance;
    private int numberOfFriends;
    private String registered;
    private String lastActive;
}
