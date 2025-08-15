package com.example.newMock1211.Controller;

import com.example.newMock1211.Model.Friends;
import com.example.newMock1211.Model.RequestDTO;
import com.example.newMock1211.Model.ResponseDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@RestController
public class MainController {

    private Logger log = LoggerFactory.getLogger(MainController.class);

    ObjectMapper mapper = new ObjectMapper();

    @PostMapping(
            value = "/json/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> postBalances(@RequestBody RequestDTO requestDTO) throws JsonProcessingException {
        try {
            ResponseDTO responseDTO = new ResponseDTO();

        String id = requestDTO.getId();
        responseDTO.setId(id);

        String guid = UUID.randomUUID().toString();
        responseDTO.setGuid(guid);

        int balance = requestDTO.getCreditBalance() + requestDTO.getDebitBalance();
        responseDTO.setBalance(balance);

        String registered = requestDTO.getRegistered();
        responseDTO.setRegistered(registered);

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        String lastActive = now.format(formatter);
        responseDTO.setLastActive(lastActive);

        if (requestDTO.getFriends() != null) {
            responseDTO.setNumberOfFriends(requestDTO.getFriends().size());
        } else {
            responseDTO.setNumberOfFriends(0);
        }

        log.error("*********** RequestDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
        log.error("*********** ResponseDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));

        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}