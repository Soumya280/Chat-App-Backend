package com.chat.chat_app_backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
//@Entity
//@Table(name = "rooms")
@Document(collection = "rooms")
public class Room {

    @Id
    private String id;
    private String roomId;

    private List<Message> messages = new ArrayList<>();

    public Room(String roomId) {
        this.id = UUID.randomUUID().toString();
        this.roomId = roomId;
    }

}
