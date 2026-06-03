package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Notification {

    @JsonProperty("ID")
    private String ID;

    @JsonProperty("Type")
    private String Type;

    @JsonProperty("Message")
    private String Message;

    @JsonProperty("Timestamp")
    private String Timestamp;
}