package kg.megalab.classroomrentservice.repositories;

import kg.megalab.classroomrentservice.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Long> {
    @Query("select b from Booking b where b.user.id = :userId")
    List<Booking> findAllByUserId(Long userId);
}
