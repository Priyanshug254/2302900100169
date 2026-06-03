package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PriorityNotification {

    private String ID;
    private String Type;
    private String Message;
    private String Timestamp;
    private int PriorityScore;
}