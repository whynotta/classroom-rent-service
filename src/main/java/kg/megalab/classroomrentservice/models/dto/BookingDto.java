package kg.megalab.classroomrentservice.models.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record BookingDto(
        Long bookingId,
        @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
        LocalDateTime startDate,
        @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
        LocalDateTime endDate,
        Long userId,
        Long roomId
) {
}
