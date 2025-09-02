package kg.megalab.classroomrentservice.models.dto;

public record RoomDto(
        Long roomId,
        String name,
        int capacity,
        String equipment
) {
}
