package kg.megalab.classroomrentservice.service.impl;

import kg.megalab.classroomrentservice.exception.UserNotFound;
import kg.megalab.classroomrentservice.models.User;
import kg.megalab.classroomrentservice.models.enums.UserRole;
import kg.megalab.classroomrentservice.repositories.UserRepo;
import kg.megalab.classroomrentservice.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User findUserById(Long userId) {
        return userRepo.findById(userId).orElseThrow(UserNotFound::new);
    }
}
