package kg.megalab.classroomrentservice.controllers;

import jakarta.validation.Valid;
import kg.megalab.classroomrentservice.models.Booking;
import kg.megalab.classroomrentservice.models.dto.BookingCreateDto;
import kg.megalab.classroomrentservice.models.dto.BookingDto;
import kg.megalab.classroomrentservice.service.BookingService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    @PostMapping("")
    public ResponseEntity<?> book(@RequestBody @Valid @DateTimeFormat(pattern = "dd.MM.yy HH:mm") BookingCreateDto bookingCreateDto){
        BookingDto bookingDto = bookingService.book(bookingCreateDto);
        return ResponseEntity.created(null).body(bookingDto);
    }
    @GetMapping("/user")
    public ResponseEntity<?> allUsersBooking(@RequestParam Long userId){
        List<BookingDto> bookingDto = bookingService.getBookingDtosByUserId(userId);
        if(bookingDto.isEmpty()){
            return ResponseEntity.notFound().build();
        }else
            return ResponseEntity.ok(bookingDto);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteBooking(@RequestParam Long bookingId,@RequestParam Long userId){
        BookingDto cancelled = bookingService.cancelBooking(bookingId,userId);
        return ResponseEntity.ok(cancelled);
    }

}
