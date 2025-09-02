package kg.megalab.classroomrentservice.service.impl;

import kg.megalab.classroomrentservice.mappers.RoomMapper;
import kg.megalab.classroomrentservice.models.Room;
import kg.megalab.classroomrentservice.models.dto.RoomDto;
import kg.megalab.classroomrentservice.repositories.RoomRepo;
import kg.megalab.classroomrentservice.service.RoomService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.SortedMap;

@Service
public class RoomServiceImpl implements RoomService {
    private final RoomRepo roomRepo;
    private final RoomMapper roomMapper;

    public RoomServiceImpl(RoomRepo roomRepo, RoomMapper roomMapper) {
        this.roomRepo = roomRepo;
        this.roomMapper = RoomMapper.INSTANCE;
    }

    @Override
    public List<RoomDto> getRoomDtos() {
        List<Room>rooms = roomRepo.findAll(Sort.by("name"));
        return roomMapper.roomsToRoomDtos(rooms);
    }

    @Override
    public List<RoomDto> findAvailableDtosByPeriod(LocalDateTime startDate, LocalDateTime endDate) {
        List<Room> rooms = roomRepo.findAvailableRooms(startDate, endDate);
        return roomMapper.roomsToRoomDtos(rooms);
    }
}
