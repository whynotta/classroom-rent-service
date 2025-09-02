package kg.megalab.classroomrentservice.service;

import jakarta.validation.Valid;
import kg.megalab.classroomrentservice.models.dto.BookingCreateDto;
import kg.megalab.classroomrentservice.models.dto.BookingDto;
import kg.megalab.classroomrentservice.models.enums.UserRole;

import java.util.List;

public interface BookingService {
    BookingDto book(@Valid BookingCreateDto bookingCreateDto);

    List<BookingDto> getBookingDtosByUserId(Long userId);

    BookingDto cancelBooking(Long bookingId, Long userId);
}
