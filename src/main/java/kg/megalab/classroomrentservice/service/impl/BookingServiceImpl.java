package kg.megalab.classroomrentservice.service.impl;

import kg.megalab.classroomrentservice.exception.BookingAlreadyCancelled;
import kg.megalab.classroomrentservice.exception.BookingNotFound;
import kg.megalab.classroomrentservice.exception.DontHavePermission;
import kg.megalab.classroomrentservice.exception.UserNotFound;
import kg.megalab.classroomrentservice.mappers.BookingMapper;
import kg.megalab.classroomrentservice.models.Booking;
import kg.megalab.classroomrentservice.models.Room;
import kg.megalab.classroomrentservice.models.User;
import kg.megalab.classroomrentservice.models.dto.BookingCreateDto;
import kg.megalab.classroomrentservice.models.dto.BookingDto;
import kg.megalab.classroomrentservice.models.enums.BookingStatus;
import kg.megalab.classroomrentservice.models.enums.UserRole;
import kg.megalab.classroomrentservice.repositories.BookingRepo;
import kg.megalab.classroomrentservice.repositories.UserRepo;
import kg.megalab.classroomrentservice.service.BookingService;
import kg.megalab.classroomrentservice.service.RoomService;
import kg.megalab.classroomrentservice.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepo bookingRepo;
    private final RoomService roomService;
    private final BookingMapper bookingMapper;
    private final UserRepo userRepo;

    public BookingServiceImpl(BookingRepo bookingRepo, RoomService roomService, BookingMapper bookingMapper, UserRepo userRepo) {
        this.bookingRepo = bookingRepo;
        this.roomService = roomService;
        this.userRepo = userRepo;
        this.bookingMapper = BookingMapper.INSTANCE;
    }

    @Override
    public BookingDto book(BookingCreateDto bookingCreateDto) {
        roomService.checkRoomIsAvailable(bookingCreateDto.roomId(),bookingCreateDto.startTime().plusSeconds(1),bookingCreateDto.endTime());

        User user = userRepo.findById(bookingCreateDto.userId()).orElseThrow(UserNotFound::new);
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

    @Override
    public BookingDto cancelBooking(Long bookingId, Long userId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(BookingNotFound::new);
        if(booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BookingAlreadyCancelled();
        }

        User currentUser = userRepo.findById(userId).orElseThrow(UserNotFound::new);
        UserRole role = currentUser.getRole();
        Long ownerId = booking.getUser().getId();
        if (role == UserRole.EMPLOYEE && !ownerId.equals(userId)) {
            throw new DontHavePermission();
        }
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepo.save(booking);
        return bookingMapper.bookingToBookingDto(booking);




    }
}
