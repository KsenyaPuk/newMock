package com.example.newMock1211.Model;

import lombok.Data;

@Data
public class Friends {

    private int id;
    private String name;

    public Friends(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
