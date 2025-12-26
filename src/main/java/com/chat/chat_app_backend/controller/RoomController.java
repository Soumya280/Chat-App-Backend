package com.chat.chat_app_backend.controller;

import com.chat.chat_app_backend.entity.Message;
import com.chat.chat_app_backend.entity.Room;
import com.chat.chat_app_backend.repository.RoomRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {


    private RoomRepository roomRepository;

    public RoomController(
            RoomRepository roomRepository
    ) {
        this.roomRepository = roomRepository;
    }

    //create room
    @PostMapping("/{roomId}")
    public ResponseEntity<?> createRoom(@PathVariable String roomId){

        if (roomRepository.findByRoomId(roomId) != null){
            return ResponseEntity.badRequest().body("Room already exists");
        }

        Room room = new Room(roomId);
        Room savedRoom = roomRepository.save(room);
        return  ResponseEntity.status(HttpStatus.CREATED).body(savedRoom);

    }

    //get room
    @GetMapping("/{roomId}")
    public ResponseEntity<?> getRoom(
            @PathVariable String roomId
    ){

        Room room = roomRepository.findByRoomId(roomId);
        if (room == null){
            return ResponseEntity.badRequest().body("Room does not exist");
        }

        return ResponseEntity.ok(room);
    }

    @GetMapping
    public ResponseEntity<List<String>> getRooms(){
        List<String> rooms = roomRepository.findAll()
                .stream()
                .map(Room::getRoomId)
                .toList();
        return ResponseEntity.ok(rooms);
    }

    //get messages of the room
    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(
            @PathVariable String roomId,
            @RequestParam(value = "page", defaultValue = "0", required = false) int page,
            @RequestParam(value = "size", defaultValue = "20", required = false) int size
    ){
        Room room = roomRepository.findByRoomId(roomId);
        if (room == null){
            return ResponseEntity.badRequest().build();
        }

        List<Message> messages = room.getMessages();

        int start = Math.max(0, messages.size() - (page+1) * size);
        int end =  Math.min(messages.size(), start + size);

        List<Message> paginatedMessages = messages.subList(start, end);
        return ResponseEntity.ok(paginatedMessages);
    }

}
