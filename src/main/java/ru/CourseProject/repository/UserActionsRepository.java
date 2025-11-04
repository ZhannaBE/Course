package ru.CourseProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.CourseProject.entity.UserActions;

public interface UserActionsRepository extends JpaRepository<UserActions, Long> {

}
