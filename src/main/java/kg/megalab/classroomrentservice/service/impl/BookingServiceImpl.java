package kg.megalab.classroomrentservice.service.impl;

import kg.megalab.classroomrentservice.mappers.BookingMapper;
import kg.megalab.classroomrentservice.models.Booking;
import kg.megalab.classroomrentservice.models.Room;
import kg.megalab.classroomrentservice.models.User;
import kg.megalab.classroomrentservice.models.dto.BookingCreateDto;
import kg.megalab.classroomrentservice.models.dto.BookingDto;
import kg.megalab.classroomrentservice.models.enums.BookingStatus;
import kg.megalab.classroomrentservice.repositories.BookingRepo;
import kg.megalab.classroomrentservice.service.BookingService;
import kg.megalab.classroomrentservice.service.RoomService;
import kg.megalab.classroomrentservice.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepo bookingRepo;
    private final UserService userService;
    private final RoomService roomService;
    private final BookingMapper bookingMapper;

    public BookingServiceImpl(BookingRepo bookingRepo, UserService userService, RoomService roomService, BookingMapper bookingMapper) {
        this.bookingRepo = bookingRepo;
        this.userService = userService;
        this.roomService = roomService;
        this.bookingMapper = BookingMapper.INSTANCE;
    }

    @Override
    public BookingDto book(BookingCreateDto bookingCreateDto) {
        roomService.checkRoomIsAvailable(bookingCreateDto.roomId(),bookingCreateDto.startTime().plusSeconds(1),bookingCreateDto.endTime());

        User user = userService.findUserById(bookingCreateDto.userId());
        Room room = roomService.findRoomById(bookingCreateDto.roomId());
        Booking booking = bookingMapper.toBooking(bookingCreateDto, user, room, BookingStatus.ACTIVE);
        booking = bookingRepo.save(booking);

        return bookingMapper.bookingToBookingDto(booking);
    }

    @Override
    public List<BookingDto> getBookingDtosByUserId(Long userId) {
        List<Booking> bookings = bookingRepo.findAllByUserId(userId);
        return bookingMapper.bookingsToBookingDtos(bookings);
    }
}
