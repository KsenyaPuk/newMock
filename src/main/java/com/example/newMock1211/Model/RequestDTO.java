package com.example.newMock1211.Model;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class RequestDTO {

    private String id;
    private String guid;
    private String isActive;
    private int debitBalance;
    private int creditBalance;
    private String phone;
    private String address;
    private String registered;
    private List<Friends> friends;

}
