package kg.megalab.classroomrentservice.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import kg.megalab.classroomrentservice.models.enums.BookingStatus;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Booking {
    @Id
    @GeneratedValue
    Long id;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime startDate;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime endDate;
    @Enumerated(EnumType.STRING)
    BookingStatus status;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    User user;
    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    Room room;



}

