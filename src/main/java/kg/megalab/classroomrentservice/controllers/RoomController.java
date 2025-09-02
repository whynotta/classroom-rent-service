package kg.megalab.classroomrentservice.controllers;

import kg.megalab.classroomrentservice.models.dto.RoomDto;
import kg.megalab.classroomrentservice.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping("")
    public ResponseEntity<?> getAllRooms(){
        List<RoomDto> roomDtos = roomService.getRoomDtos();
        if(roomDtos.isEmpty()){
            return ResponseEntity.noContent().build();
        }else
            return ResponseEntity.ok(roomDtos);

    }
}
