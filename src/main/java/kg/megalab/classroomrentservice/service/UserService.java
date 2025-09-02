package kg.megalab.classroomrentservice.service;

import jakarta.validation.constraints.NotNull;
import kg.megalab.classroomrentservice.models.User;

public interface UserService {
    User findUserById(@NotNull(message = "Укажите айди сотрудника") Long userId);
}
