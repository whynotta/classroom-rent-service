package kg.megalab.classroomrentservice.service;

import jakarta.validation.constraints.NotNull;
import kg.megalab.classroomrentservice.models.Room;
import kg.megalab.classroomrentservice.models.dto.RoomDto;

import java.time.LocalDateTime;
import java.util.List;

public interface RoomService {
    List<RoomDto> getRoomDtos();

    List<RoomDto> findAvailableDtosByPeriod(LocalDateTime startDate, LocalDateTime endDate);

    Room findRoomById(@NotNull(message = "Укажите айди аудитории") Long roomId);

    void checkRoomIsAvailable(Long roomId,LocalDateTime startDate,LocalDateTime endDate);
}
