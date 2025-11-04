package ru.CourseProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.CourseProject.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}