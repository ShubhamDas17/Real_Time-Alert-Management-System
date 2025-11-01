package com.smartalert.repository;

import com.smartalert.entity.UserAlertStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserAlertStatusRepository extends JpaRepository<UserAlertStatus, Long> {
    List<UserAlertStatus> findByUserId(Long userId);
}
