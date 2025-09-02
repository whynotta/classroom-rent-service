package kg.megalab.classroomrentservice.mappers;

import kg.megalab.classroomrentservice.models.Booking;
import kg.megalab.classroomrentservice.models.Room;
import kg.megalab.classroomrentservice.models.User;
import kg.megalab.classroomrentservice.models.dto.BookingCreateDto;
import kg.megalab.classroomrentservice.models.dto.BookingDto;
import kg.megalab.classroomrentservice.models.enums.BookingStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    BookingMapper INSTANCE = Mappers.getMapper(BookingMapper.class);

    @Mapping(source = "bookingCreateDto.startTime",target = "startDate")
    @Mapping(source = "bookingCreateDto.endTime",target = "endDate")
    @Mapping(target = "id", ignore = true)
    Booking toBooking(BookingCreateDto bookingCreateDto, User user, Room room,BookingStatus status);
    @Mapping(source = "id",target = "bookingId")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "room.id", target = "roomId")
    BookingDto bookingToBookingDto(Booking booking);


    List<BookingDto> bookingsToBookingDtos(List<Booking> bookings);
}
