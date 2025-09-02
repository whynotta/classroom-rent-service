package kg.megalab.classroomrentservice.service;

import jakarta.validation.Valid;
import kg.megalab.classroomrentservice.models.dto.BookingCreateDto;
import kg.megalab.classroomrentservice.models.dto.BookingDto;

public interface BookingService {
    BookingDto book(@Valid BookingCreateDto bookingCreateDto);
}
