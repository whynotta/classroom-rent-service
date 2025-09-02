package kg.megalab.classroomrentservice.models.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record BookingCreateDto(
        @NotNull(message = "Укажите айди сотрудника")
        Long userId,
        @NotNull(message = "Укажите айди аудитории")
        Long roomId,
        @Future(message = "Дата начала бронирования должна быть в будущем")
        @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
        LocalDateTime startTime,
        @Future(message = "Дата завершения бронирования должна быть в будущем")
        @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
        LocalDateTime endTime
) {
}
