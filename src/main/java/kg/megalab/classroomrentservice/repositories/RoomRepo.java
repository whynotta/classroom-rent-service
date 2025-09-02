package kg.megalab.classroomrentservice.repositories;

import kg.megalab.classroomrentservice.models.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RoomRepo extends JpaRepository<Room,Long> {
    @Query("select u from Room u where u.id not in "+
            "(select b.room.id from Booking b where b.status ='Active' and "+
            "(:startDate between b.startDate and b.endDate or "+
            "b.startDate between :startDate and :endDate))")
    List<Room> findAvailableRooms(LocalDateTime startDate, LocalDateTime endDate);
}
