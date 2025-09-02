package kg.megalab.classroomrentservice.service;

import jakarta.validation.constraints.NotNull;
import kg.megalab.classroomrentservice.models.User;
import kg.megalab.classroomrentservice.models.enums.UserRole;

public interface UserService {
    User findUserById(@NotNull(message = "Укажите айди сотрудника") Long userId);

}
